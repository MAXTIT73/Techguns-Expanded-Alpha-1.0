package com.TGaddon.techgunsexpanded.hud;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityFlying;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import techguns.gui.player.TGPlayerInventoryGui;
import techguns.items.guns.GenericGun;
import techguns.items.guns.GenericGunMeleeCharge;

/**
 * Predictive Targeting System, client side (MFTAS-style lead indicator).
 *
 * Active with the upgrade on the helmet, a Techguns gun in the main hand and
 * a mode other than Off. Every tick, for each moving living target in front
 * of the player (within 60 degrees of the crosshair and the gun's range), the
 * target's velocity is estimated (smoothed position change per tick) and the
 * point is computed where the gun's projectile meets it: Techguns projectiles
 * fly at the gun's bullet speed from the eyes, lose 1% of their speed each
 * tick (drag 0.99) and fall by the gun's gravity, so the flight time to a
 * distance D is n = ln(1 - D*0.01/speed) / ln(0.99); the aim point
 * target + velocity * n is iterated to a fixed point, then raised by the drop
 * over n ticks. A semi-transparent light-blue circle is drawn there (constant
 * on-screen size, through walls), with a faint line from the target.
 *
 * Modes (key K, or the 7th button in Techguns' inventory tab): all targets,
 * ground only, flying only, off. Flying: flying mob types (EntityFlying -
 * Ghasts, Techguns' attack helicopter -, dragons and other multi-part mobs,
 * Wither, Blaze, Vex, Bat), mobs without gravity, and anything that has been
 * off the ground (not in water, not riding) for over a second - which covers
 * modded dragons in flight.
 */
public final class PredictiveTargetingClient {

    public enum Mode {
        ALL("all", 0xFF40E040), GROUND("ground", 0xFFE0C040), AIR("air", 0xFF40C8FF), OFF("off", 0xFFE04040);

        final String key;
        final int light;

        Mode(String key, int light) {
            this.key = key;
            this.light = light;
        }

        Mode next() {
            return values()[(this.ordinal() + 1) % values().length];
        }

        String label() {
            return I18n.format("techguns_expanded.predictive_targeting.mode." + this.key);
        }
    }

    public static final int COLOR = 0x40C8FF;
    private static final double MAX_ANGLE_COS = Math.cos(Math.toRadians(60.0D));
    private static final double MAX_RANGE = 200.0D;
    private static final double MIN_SPEED = 0.02D;   // blocks/tick: slower targets get no marker
    private static final int MAX_MARKERS = 16;
    private static final int AIR_TICKS = 20;
    private static final double DRAG = 0.99D;

    public static KeyBinding KEY_MODE;
    private static Mode mode = Mode.ALL;

    private static final Int2ObjectOpenHashMap<Track> TRACKS = new Int2ObjectOpenHashMap<>();

    private static Field fSpeed, fGravity, fRange;

    /** Per-entity state: smoothed velocity, time in the air, current lead offset. */
    static final class Track {
        double lx, ly, lz, vx, vy, vz;
        int air;
        boolean fresh = true;
        long seen;
        boolean show;
        double ox, oy, oz;     // aim point - target centre
        double angle;
    }

    private PredictiveTargetingClient() {
    }

    public static void init() {
        KEY_MODE = new KeyBinding("key.techguns_expanded.cycle_predictive_targeting", Keyboard.KEY_K,
                "techguns.key.categories.techguns");
        ClientRegistry.registerKeyBinding(KEY_MODE);
        try {
            fSpeed = ReflectionHelper.findField(GenericGun.class, "speed");
            fGravity = ReflectionHelper.findField(GenericGun.class, "gravity");
            fRange = ReflectionHelper.findField(GenericGun.class, "ticksToLive");
        } catch (Exception e) {
            fSpeed = null;
        }
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(PredictiveTargetingClient.class);
    }

    public static void cycleMode() {
        mode = mode.next();
        if (mode == Mode.OFF) {
            TRACKS.clear();
        }
        EntityPlayer player = Minecraft.getMinecraft().player;
        if (player != null) {
            player.sendStatusMessage(new TextComponentString(I18n.format("techguns_expanded.predictive_targeting.name")
                    + ": " + modeColor() + mode.label()), true);
        }
    }

    private static TextFormatting modeColor() {
        switch (mode) {
            case ALL: return TextFormatting.GREEN;
            case GROUND: return TextFormatting.YELLOW;
            case AIR: return TextFormatting.AQUA;
            default: return TextFormatting.RED;
        }
    }

    /** The gun in the main hand, if it shoots projectiles. */
    private static GenericGun heldGun(EntityPlayer player) {
        ItemStack stack = player.getHeldItemMainhand();
        if (stack.isEmpty() || !(stack.getItem() instanceof GenericGun)
                || stack.getItem() instanceof GenericGunMeleeCharge) {
            return null;
        }
        GenericGun gun = (GenericGun) stack.getItem();
        return gun.isShootWithLeftClick() ? gun : null;
    }

    // ------------------------------------------------------------------ events

    @SubscribeEvent
    public static void onKey(InputEvent.KeyInputEvent event) {
        if (KEY_MODE != null && KEY_MODE.isPressed()) {
            cycleMode();
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayer player = mc.player;
        GenericGun gun = player == null ? null : heldGun(player);
        if (mc.world == null || mode == Mode.OFF || fSpeed == null || gun == null || player.isSpectator()
                || !PredictiveTargeting.hasUpgrade(player)) {
            TRACKS.clear();
            return;
        }
        double speed, gravity, range;
        try {
            speed = fSpeed.getFloat(gun);
            gravity = fGravity.getDouble(gun);
            range = Math.min(MAX_RANGE, Math.max(16.0D, fRange.getInt(gun)));
        } catch (Exception e) {
            TRACKS.clear();
            return;
        }
        if (speed <= 0.0D) {
            TRACKS.clear();
            return;
        }
        long now = mc.world.getTotalWorldTime();
        Vec3d eye = player.getPositionEyes(1.0F);
        Vec3d look = player.getLookVec();

        List<Track> shown = new ArrayList<>();
        for (Entity e : new ArrayList<>(mc.world.loadedEntityList)) {
            if (!(e instanceof EntityLivingBase) || e == player || e.isDead || e instanceof EntityArmorStand
                    || e.isInvisible() || e.isRidingOrBeingRiddenBy(player)
                    || (e instanceof EntityPlayer && ((EntityPlayer) e).isSpectator())) {
                continue;
            }
            Vec3d centre = new Vec3d(e.posX, e.posY + e.height * 0.5D, e.posZ);
            Vec3d to = centre.subtract(eye);
            double dist = to.lengthVector();
            if (dist > range || dist < 1.0D) {
                continue;
            }
            Track t = TRACKS.get(e.getEntityId());
            if (t == null) {
                t = new Track();
                TRACKS.put(e.getEntityId(), t);
            }
            updateTrack(t, e, now);
            t.show = false;
            double cos = to.dotProduct(look) / dist;
            if (cos < MAX_ANGLE_COS) {
                continue;
            }
            boolean flying = isFlying(e, t);
            if ((mode == Mode.GROUND && flying) || (mode == Mode.AIR && !flying)) {
                continue;
            }
            double vy = (!flying && e.onGround) ? 0.0D : t.vy;
            if (t.vx * t.vx + vy * vy + t.vz * t.vz < MIN_SPEED * MIN_SPEED) {
                continue;
            }
            Vec3d aim = lead(eye, centre, t.vx, vy, t.vz, speed, gravity);
            if (aim == null) {
                continue;
            }
            t.ox = aim.x - centre.x;
            t.oy = aim.y - centre.y;
            t.oz = aim.z - centre.z;
            t.angle = -cos;
            t.show = true;
            shown.add(t);
        }
        if (shown.size() > MAX_MARKERS) {
            shown.sort((a, b) -> Double.compare(a.angle, b.angle));
            for (int i = MAX_MARKERS; i < shown.size(); i++) {
                shown.get(i).show = false;
            }
        }
        TRACKS.values().removeIf(t -> now - t.seen > 40);
    }

    private static void updateTrack(Track t, Entity e, long now) {
        if (t.fresh || now - t.seen > 5) {
            t.vx = t.vy = t.vz = 0.0D;
        } else {
            double dx = e.posX - t.lx, dy = e.posY - t.ly, dz = e.posZ - t.lz;
            if (dx * dx + dy * dy + dz * dz > 64.0D) {      // teleported
                dx = dy = dz = 0.0D;
            }
            int steps = (int) Math.max(1L, now - t.seen);
            dx /= steps; dy /= steps; dz /= steps;
            t.vx = t.vx * 0.5D + dx * 0.5D;
            t.vy = t.vy * 0.5D + dy * 0.5D;
            t.vz = t.vz * 0.5D + dz * 0.5D;
        }
        boolean airborne = !e.onGround && !e.isInWater() && !e.isInLava() && !e.isRiding()
                && !(e instanceof EntityLivingBase && ((EntityLivingBase) e).isOnLadder());
        t.air = airborne ? t.air + 1 : 0;
        t.lx = e.posX;
        t.ly = e.posY;
        t.lz = e.posZ;
        t.seen = now;
        t.fresh = false;
    }

    static boolean isFlying(Entity e, Track t) {
        return e instanceof EntityFlying || e instanceof IEntityMultiPart || e instanceof EntityDragon
                || e instanceof EntityWither || e instanceof EntityBlaze || e instanceof EntityVex
                || e instanceof EntityBat || e.hasNoGravity() || t.air > AIR_TICKS;
    }

    /** Ticks for a projectile with this muzzle speed to cover distance d (drag 0.99), or -1. */
    static double ticksFor(double d, double speed) {
        double x = 1.0D - d * (1.0D - DRAG) / speed;
        if (x <= 0.0D) {
            return -1.0D;
        }
        return Math.log(x) / Math.log(DRAG);
    }

    /** The aim point for a target at c moving by (vx,vy,vz) per tick; null if out of reach. */
    static Vec3d lead(Vec3d eye, Vec3d c, double vx, double vy, double vz, double speed, double gravity) {
        double t = c.distanceTo(eye) / speed;
        Vec3d aim = c;
        for (int i = 0; i < 8; i++) {
            aim = new Vec3d(c.x + vx * t, c.y + vy * t, c.z + vz * t);
            double n = ticksFor(aim.distanceTo(eye), speed);
            if (n < 0.0D || n > 600.0D) {
                return null;
            }
            if (Math.abs(n - t) < 0.01D) {
                t = n;
                break;
            }
            t = n;
        }
        if (gravity != 0.0D) {
            // Drop over t ticks: velocity after i ticks -g(1-0.99^i)/0.01, summed.
            double drop = 0.0D, v = 0.0D;
            int whole = (int) Math.floor(t);
            for (int i = 0; i < whole; i++) {
                drop += v;
                v = v * DRAG - gravity;
            }
            drop += v * (t - whole);
            aim = aim.addVector(0.0D, -drop, 0.0D);
        }
        return aim;
    }

    @SubscribeEvent
    public static void onRenderWorldLast(RenderWorldLastEvent event) {
        if (TRACKS.isEmpty()) {
            return;
        }
        Minecraft mc = Minecraft.getMinecraft();
        Entity cam = mc.getRenderViewEntity();
        if (cam == null || mc.world == null || mc.gameSettings.hideGUI) {
            return;
        }
        float pt = event.getPartialTicks();
        double cx = cam.lastTickPosX + (cam.posX - cam.lastTickPosX) * pt;
        double cy = cam.lastTickPosY + (cam.posY - cam.lastTickPosY) * pt;
        double cz = cam.lastTickPosZ + (cam.posZ - cam.lastTickPosZ) * pt;
        // Camera right / up vectors (as particles use them).
        double rx = ActiveRenderInfo.getRotationX(), rz = ActiveRenderInfo.getRotationYZ();
        double ux = ActiveRenderInfo.getRotationXY(), uy = ActiveRenderInfo.getRotationZ(),
                uz = ActiveRenderInfo.getRotationXZ();

        GlStateManager.pushMatrix();
        GlStateManager.disableTexture2D();
        GlStateManager.disableLighting();
        GlStateManager.disableCull();
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA,
                GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE,
                GlStateManager.DestFactor.ZERO);
        mc.entityRenderer.disableLightmap();
        GL11.glLineWidth(2.0F);
        int r = (COLOR >> 16) & 255, g = (COLOR >> 8) & 255, b = COLOR & 255;
        Tessellator tess = Tessellator.getInstance();
        BufferBuilder buf = tess.getBuffer();

        for (Int2ObjectOpenHashMap.Entry<Track> en : TRACKS.int2ObjectEntrySet()) {
            Track t = en.getValue();
            if (!t.show) {
                continue;
            }
            Entity e = mc.world.getEntityByID(en.getIntKey());
            if (e == null) {
                continue;
            }
            double ex = e.lastTickPosX + (e.posX - e.lastTickPosX) * pt - cx;
            double ey = e.lastTickPosY + (e.posY - e.lastTickPosY) * pt + e.height * 0.5D - cy;
            double ez = e.lastTickPosZ + (e.posZ - e.lastTickPosZ) * pt - cz;
            double px = ex + t.ox, py = ey + t.oy, pz = ez + t.oz;
            double d = Math.sqrt(px * px + py * py + pz * pz);
            double rad = Math.max(0.12D, d * 0.011D);

            // faint line target -> aim point
            buf.begin(GL11.GL_LINES, DefaultVertexFormats.POSITION_COLOR);
            buf.pos(ex, ey, ez).color(r, g, b, 70).endVertex();
            buf.pos(px, py, pz).color(r, g, b, 70).endVertex();
            tess.draw();
            // filled disc
            buf.begin(GL11.GL_TRIANGLE_FAN, DefaultVertexFormats.POSITION_COLOR);
            buf.pos(px, py, pz).color(r, g, b, 90).endVertex();
            for (int i = 0; i <= 24; i++) {
                double a = i * Math.PI * 2.0D / 24.0D, s = Math.sin(a) * rad, c = Math.cos(a) * rad;
                buf.pos(px + rx * c + ux * s, py + uy * s, pz + rz * c + uz * s).color(r, g, b, 90).endVertex();
            }
            tess.draw();
            // ring
            buf.begin(GL11.GL_LINE_LOOP, DefaultVertexFormats.POSITION_COLOR);
            for (int i = 0; i < 24; i++) {
                double a = i * Math.PI * 2.0D / 24.0D, s = Math.sin(a) * rad, c = Math.cos(a) * rad;
                buf.pos(px + rx * c + ux * s, py + uy * s, pz + rz * c + uz * s).color(r, g, b, 200).endVertex();
            }
            tess.draw();
        }

        GL11.glLineWidth(1.0F);
        mc.entityRenderer.enableLightmap();
        GlStateManager.disableBlend();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableCull();
        GlStateManager.enableTexture2D();
        GlStateManager.popMatrix();
    }

    // ------------------------------------------------------------------ Techguns' inventory tab button

    private static final int BUTTON_ID = 0x7E6F;
    private static ModeButton button;

    @SubscribeEvent
    public static void onGuiInit(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof TGPlayerInventoryGui) {
            GuiContainer gui = (GuiContainer) event.getGui();
            // Below the HUD Targeting System button (Techguns' 5, ours 6th, this 7th).
            button = new ModeButton(BUTTON_ID, gui.getGuiLeft() - 8, gui.getGuiTop() + 7 + 6 * 11);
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
            List<String> tip = new ArrayList<>();
            tip.add(I18n.format("techguns_expanded.predictive_targeting.name"));
            tip.add(I18n.format("techguns.tgguitooltip.current") + ": " + modeColor() + mode.label());
            EntityPlayer player = Minecraft.getMinecraft().player;
            if (player != null && !PredictiveTargeting.hasUpgrade(player)) {
                tip.add(TextFormatting.GRAY + I18n.format("techguns_expanded.predictive_targeting.noupgrade"));
            }
            tip.add(TextFormatting.GRAY + I18n.format("techguns_expanded.predictive_targeting.click"));
            tip.add(TextFormatting.GRAY + I18n.format("techguns_expanded.hud_targeting.key",
                    KEY_MODE.getDisplayName()));
            GuiUtils.drawHoveringText(tip, event.getMouseX(), event.getMouseY(), event.getGui().width,
                    event.getGui().height, -1, Minecraft.getMinecraft().fontRenderer);
        }
    }

    /** Looks like Techguns' toggle buttons; the light shows the mode. */
    static class ModeButton extends GuiButton {

        ModeButton(int id, int x, int y) {
            super(id, x, y, 11, 11, "");
        }

        @Override
        public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
            if (super.mousePressed(mc, mouseX, mouseY)) {
                cycleMode();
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
            drawRect(this.x + 3, this.y + 3, this.x + 8, this.y + 8, 0xFF202020);
            drawRect(this.x + 4, this.y + 4, this.x + 7, this.y + 7, mode.light);
        }
    }
}
