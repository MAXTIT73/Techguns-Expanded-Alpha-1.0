package com.TGaddon.techgunsexpanded.hud;

import java.util.ArrayList;
import java.util.List;

import org.lwjgl.input.Keyboard;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import techguns.gui.player.TGPlayerInventoryGui;

/**
 * CLIENT ONLY. The HUD Targeting System at work.
 *
 * Every 4 ticks, for each living thing in render distance: the length of solid
 * block (opaque full blocks; glass, leaves, trapdoors, ... don't count) on the
 * line from the player's eyes to it (to its middle and to its head - the
 * thinner wins). No solid block: outlined at any distance it is rendered at.
 * Otherwise only up to 32 blocks / 2^thickness: 32 seen through nothing but
 * air-gaps... 16 through a 1-block wall, 8 through 2 blocks, etc.
 *
 * The outline is Minecraft's Glowing outline (TGEClassTransformer makes
 * RenderGlobal.isOutlineActive ask forceOutline, Render.getTeamColor ask
 * outlineColor): white, or light blue when what is behind the mob (the first
 * block past it along the line of sight) is a light colour - snow, quartz,
 * white wool... - so it always stands out.
 *
 * On / off: key "Toggle HUD Targeting System" (L), or the 6th toggle button in
 * Techguns' inventory tab. It is a client setting (on by default each start).
 */
public final class HudTargetingClient {

    public static final int COLOR_WHITE = 0xFFFFFF;
    public static final int COLOR_LIGHT_BLUE = 0x40C8FF;

    /** Seen through walls up to BASE_RANGE / 2^(blocks of wall). */
    public static final double BASE_RANGE = 32.0D;

    /** Brightness (0-1) of the block behind above which the outline turns light blue. */
    private static final double BRIGHT_BACKGROUND = 0.72D;

    private static final int UPDATE_EVERY = 4;

    public static KeyBinding KEY_TOGGLE;

    private static boolean enabled = true;

    /** Entity id -> outline colour, of the entities outlined now. */
    private static final Int2IntOpenHashMap OUTLINED = new Int2IntOpenHashMap();

    private static int tickCounter;

    private HudTargetingClient() {
    }

    /** Client init. */
    public static void init() {
        KEY_TOGGLE = new KeyBinding("key.techguns_expanded.toggle_hud_targeting", Keyboard.KEY_L,
                "techguns.key.categories.techguns");
        ClientRegistry.registerKeyBinding(KEY_TOGGLE);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(HudTargetingClient.class);
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void toggle() {
        enabled = !enabled;
        if (!enabled) {
            OUTLINED.clear();
        }
        EntityPlayer player = Minecraft.getMinecraft().player;
        if (player != null) {
            String state = enabled ? TextFormatting.GREEN + I18n.format("techguns.tgguitooltip.on")
                    : TextFormatting.RED + I18n.format("techguns.tgguitooltip.off");
            player.sendStatusMessage(new TextComponentString(
                    I18n.format("techguns_expanded.hud_targeting.name") + ": " + state), true);
        }
    }

    private static boolean active(EntityPlayer player) {
        return enabled && player != null && !player.isSpectator() && HudTargeting.hasUpgrade(player);
    }

    // ------------------------------------------------------------------ hooks (TGEClassTransformer)

    /** RenderGlobal.isOutlineActive: outline this entity (if it is in view). */
    public static boolean forceOutline(Entity entity, ICamera camera) {
        if (OUTLINED.isEmpty() || !OUTLINED.containsKey(entity.getEntityId())) {
            return false;
        }
        return entity.ignoreFrustumCheck || camera == null
                || camera.isBoundingBoxInFrustum(entity.getRenderBoundingBox());
    }

    /** Render.getTeamColor: our colour for an entity we outline (a really glowing one keeps its own). */
    public static boolean hasOutlineColor(Entity entity) {
        return !OUTLINED.isEmpty() && !entity.isGlowing() && OUTLINED.containsKey(entity.getEntityId());
    }

    public static int outlineColor(Entity entity) {
        return OUTLINED.get(entity.getEntityId());
    }

    // ------------------------------------------------------------------ events

    @SubscribeEvent
    public static void onKey(InputEvent.KeyInputEvent event) {
        if (KEY_TOGGLE != null && KEY_TOGGLE.isPressed()) {
            toggle();
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayer player = mc.player;
        if (mc.world == null || !active(player)) {
            OUTLINED.clear();
            return;
        }
        if (++tickCounter % UPDATE_EVERY != 0) {
            return;
        }
        update(mc.world, player, mc.gameSettings.renderDistanceChunks * 16.0D);
    }

    private static void update(World world, EntityPlayer player, double renderRange) {
        OUTLINED.clear();
        Vec3d eye = player.getPositionEyes(1.0F);
        List<Entity> entities = new ArrayList<>(world.loadedEntityList);
        for (Entity e : entities) {
            if (!(e instanceof EntityLivingBase) || e == player || e instanceof EntityArmorStand || e.isDead) {
                continue;
            }
            Vec3d mid = new Vec3d(e.posX, e.posY + e.height * 0.5D, e.posZ);
            Vec3d head = new Vec3d(e.posX, e.posY + e.height * 0.85D, e.posZ);
            double dist = eye.distanceTo(mid);
            if (dist > renderRange) {
                continue;
            }
            // Wall thickness allowed at this distance: 32 / 2^t >= dist.
            double maxWall = dist <= BASE_RANGE ? Math.log(BASE_RANGE / Math.max(dist, 0.001D)) / Math.log(2) : 0.0D;
            double wall = Math.min(solidLength(world, eye, mid, maxWall), solidLength(world, eye, head, maxWall));
            boolean visible = wall <= 0.0D || (dist <= BASE_RANGE && dist <= BASE_RANGE / Math.pow(2.0D, wall));
            if (visible) {
                OUTLINED.put(e.getEntityId(), brightBehind(world, eye, mid, e) ? COLOR_LIGHT_BLUE : COLOR_WHITE);
            }
        }
    }

    private static boolean solidAt(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        return state.isOpaqueCube();
    }

    /**
     * Length of the segment from -> to that runs through solid blocks (a voxel
     * walk), or more than limit as soon as it is (only "more than limit" then
     * matters). A segment ending inside the target's own block counts too.
     */
    private static double solidLength(World world, Vec3d from, Vec3d to, double limit) {
        double dx = to.x - from.x, dy = to.y - from.y, dz = to.z - from.z;
        double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (len < 1.0E-6D) {
            return 0.0D;
        }
        int x = MathHelper.floor(from.x), y = MathHelper.floor(from.y), z = MathHelper.floor(from.z);
        int ex = MathHelper.floor(to.x), ey = MathHelper.floor(to.y), ez = MathHelper.floor(to.z);
        int sx = dx > 0 ? 1 : -1, sy = dy > 0 ? 1 : -1, sz = dz > 0 ? 1 : -1;
        // t (0..1 along the segment) at the next voxel border on each axis, and per voxel step
        double tdx = dx != 0 ? Math.abs(1.0D / dx) : Double.MAX_VALUE;
        double tdy = dy != 0 ? Math.abs(1.0D / dy) : Double.MAX_VALUE;
        double tdz = dz != 0 ? Math.abs(1.0D / dz) : Double.MAX_VALUE;
        double tx = dx != 0 ? ((sx > 0 ? (x + 1 - from.x) : (from.x - x)) * tdx) : Double.MAX_VALUE;
        double ty = dy != 0 ? ((sy > 0 ? (y + 1 - from.y) : (from.y - y)) * tdy) : Double.MAX_VALUE;
        double tz = dz != 0 ? ((sz > 0 ? (z + 1 - from.z) : (from.z - z)) * tdz) : Double.MAX_VALUE;
        double t = 0.0D, solid = 0.0D;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int guard = 0; guard < 2048; guard++) {
            double next = Math.min(1.0D, Math.min(tx, Math.min(ty, tz)));
            // The viewer's own block (eyes inside a block) doesn't count.
            if (guard > 0 && solidAt(world, pos.setPos(x, y, z))) {
                solid += (next - t) * len;
                if (solid > limit) {
                    return solid;
                }
            }
            if (next >= 1.0D || (x == ex && y == ey && z == ez)) {
                break;
            }
            t = next;
            if (tx <= ty && tx <= tz) {
                x += sx;
                tx += tdx;
            } else if (ty <= tz) {
                y += sy;
                ty += tdy;
            } else {
                z += sz;
                tz += tdz;
            }
        }
        return solid;
    }

    /** The first block behind the entity along the line of sight has a light colour. */
    private static boolean brightBehind(World world, Vec3d eye, Vec3d target, Entity e) {
        Vec3d dir = target.subtract(eye).normalize();
        double half = Math.max(e.width, e.height) * 0.75D + 0.25D;
        Vec3d start = target.add(dir.scale(half));
        Vec3d end = target.add(dir.scale(48.0D));
        RayTraceResult hit = world.rayTraceBlocks(start, end, false, true, false);
        if (hit == null || hit.typeOfHit != RayTraceResult.Type.BLOCK) {
            return false;
        }
        IBlockState state = world.getBlockState(hit.getBlockPos());
        MapColor color = state.getMapColor(world, hit.getBlockPos());
        if (color == null || color == MapColor.AIR) {
            return false;
        }
        int c = color.colorValue;
        double lum = (0.299D * ((c >> 16) & 255) + 0.587D * ((c >> 8) & 255) + 0.114D * (c & 255)) / 255.0D;
        return lum >= BRIGHT_BACKGROUND;
    }

    // ------------------------------------------------------------------ Techguns' inventory tab button

    private static final int BUTTON_ID = 0x7E6E;

    /** Our button in the open Techguns inventory tab (for its tooltip). */
    private static ToggleButton button;

    @SubscribeEvent
    public static void onGuiInit(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof TGPlayerInventoryGui) {
            GuiContainer gui = (GuiContainer) event.getGui();
            // Techguns' 5 toggle buttons: x guiLeft - 8, y guiTop + 7 + i * 11.
            button = new ToggleButton(BUTTON_ID, gui.getGuiLeft() - 8, gui.getGuiTop() + 7 + 5 * 11);
            event.getButtonList().add(button);
        }
    }

    @SubscribeEvent
    public static void onGuiDraw(GuiScreenEvent.DrawScreenEvent.Post event) {
        if (!(event.getGui() instanceof TGPlayerInventoryGui)) {
            return;
        }
        GuiButton b = button;
        if (b != null && b.isMouseOver()) {
            {
                List<String> tip = new ArrayList<>();
                tip.add(I18n.format("techguns_expanded.hud_targeting.name"));
                tip.add(I18n.format("techguns.tgguitooltip.current") + ": "
                        + (enabled ? TextFormatting.GREEN + I18n.format("techguns.tgguitooltip.on")
                                : TextFormatting.RED + I18n.format("techguns.tgguitooltip.off")));
                EntityPlayer player = Minecraft.getMinecraft().player;
                if (player != null && !HudTargeting.hasUpgrade(player)) {
                    tip.add(TextFormatting.GRAY + I18n.format("techguns_expanded.hud_targeting.noupgrade"));
                }
                tip.add(TextFormatting.GRAY + I18n.format("techguns_expanded.hud_targeting.key",
                        KEY_TOGGLE.getDisplayName()));
                GuiUtils.drawHoveringText(tip, event.getMouseX(), event.getMouseY(), event.getGui().width,
                        event.getGui().height, -1, Minecraft.getMinecraft().fontRenderer);
            }
        }
    }

    /** Looks like Techguns' toggle buttons; the light is green / red. */
    static class ToggleButton extends GuiButton {

        ToggleButton(int id, int x, int y) {
            super(id, x, y, 11, 11, "");
        }

        @Override
        public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
            if (super.mousePressed(mc, mouseX, mouseY)) {
                toggle();
                return true;
            }
            return false;
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
            if (!this.visible) {
                return;
            }
            this.hovered = mouseX >= this.x && mouseY >= this.y && mouseX < this.x + this.width
                    && mouseY < this.y + this.height;
            int k = this.getHoverState(this.hovered);
            GuiUtils.drawContinuousTexturedBox(BUTTON_TEXTURES, this.x, this.y, 0, 46 + k * 20, this.width,
                    this.height, 200, 20, 2, 3, 2, 2, this.zLevel);
            int c = enabled ? 0xFF40E040 : 0xFFE04040;
            drawRect(this.x + 3, this.y + 3, this.x + 8, this.y + 8, 0xFF202020);
            drawRect(this.x + 4, this.y + 4, this.x + 7, this.y + 7, c);
        }
    }
}
