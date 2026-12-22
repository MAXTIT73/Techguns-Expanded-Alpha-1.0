package com.TGaddon.techgunsexpanded.weapons;

import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import techguns.TGSounds;
import techguns.capabilities.TGExtendedPlayer;
import techguns.entities.projectiles.GenericProjectile;

/**
 * Homing Railgun Ammo lock, client side: Techguns' Guided Missile Launcher
 * lock-on (GuidedMissileLauncher.traceTarget), driven by our own condition -
 * Railgun in the main hand, loaded with Homing ammo, in the scope, Shift and
 * right mouse button held. It fills the same player fields as the launcher
 * (TGExtendedPlayer.lockOnEntity / lockOnTicks), so Techguns draws its lock
 * HUD for the railgun too (the gun has setLockOn). The beeps are the
 * launcher's. When the lock completes or goes away, the server is told
 * (RailgunLock).
 */
@SideOnly(Side.CLIENT)
public final class RailgunLockClient {

    /** As GuidedMissileLauncher.LOCK_ERROR_THRESHOLD. */
    private static final double LOCK_ERROR = 0.5D;

    private boolean ownsLock = false;
    private int sentId = -1;
    private int beepTick = 0;

    private RailgunLockClient() {}

    public static void init() {
        MinecraftForge.EVENT_BUS.register(new RailgunLockClient());
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayer player = mc.player;
        if (player == null || mc.world == null) {
            this.ownsLock = false;
            this.sentId = -1;
            return;
        }
        TGExtendedPlayer epc = TGExtendedPlayer.get(player);
        if (epc == null) {
            return;
        }
        ItemStack stack = player.getHeldItemMainhand();
        boolean holding = !stack.isEmpty() && stack.getItem() instanceof ItemRailgunSniperRifle;
        ItemRailgunSniperRifle gun = holding ? (ItemRailgunSniperRifle) stack.getItem() : null;
        boolean homing = holding && gun.isHomingLoaded(stack) && gun.getCurrentAmmo(stack) > 0;

        if (!homing) {
            if (this.ownsLock) {
                epc.lockOnEntity = null;
                epc.lockOnTicks = 0;
                this.ownsLock = false;
            }
            this.sync(-1);
            return;
        }
        this.ownsLock = true;

        boolean locking = gun.isZooming() && player.isSneaking() && mc.currentScreen == null
                && mc.gameSettings.keyBindUseItem.isKeyDown();
        int lockTicks = gun.getLockOnTicks();
        if (locking) {
            this.trace(player, epc, lockTicks, gun.getLockOnPersistTicks());
            this.beepTick++;
            if (epc.lockOnEntity != null && epc.lockOnTicks >= lockTicks) {
                if (this.beepTick % 4 == 0) player.playSound(TGSounds.LOCKED_BEEP, 1.0F, 1.0F);
            } else if (epc.lockOnTicks > 0) {
                if (this.beepTick % 4 == 0) player.playSound(TGSounds.LOCKON_BEEP, 1.0F, 1.0F);
            } else if (this.beepTick % 12 == 0) {
                player.playSound(TGSounds.LOCKON_BEEP, 0.5F, 1.0F);
            }
        } else {
            // Released: an acquired lock fades over its persist time, a partial one at once.
            if (epc.lockOnEntity != null && (epc.lockOnTicks <= lockTicks || !epc.lockOnEntity.isEntityAlive())) {
                epc.lockOnTicks = 0;
            }
            if (epc.lockOnTicks > 0) {
                epc.lockOnTicks--;
            }
            if (epc.lockOnTicks <= 0) {
                epc.lockOnEntity = null;
                epc.lockOnTicks = 0;
            }
        }

        boolean locked = epc.lockOnEntity != null && epc.lockOnEntity.isEntityAlive() && epc.lockOnTicks > lockTicks;
        this.sync(locked ? epc.lockOnEntity.getEntityId() : -1);
    }

    private void sync(int id) {
        if (id != this.sentId) {
            this.sentId = id;
            RailgunLock.sendLock(id);
        }
    }

    /** GuidedMissileLauncher.traceTarget, for our lock time. */
    private void trace(EntityPlayer shooter, TGExtendedPlayer epc, int lockTicks, int persistTicks) {
        Vec3d start = new Vec3d(shooter.posX, shooter.posY + shooter.getEyeHeight(), shooter.posZ);
        Vec3d end = start.add(shooter.getLookVec().scale(RailgunLock.LOCK_RANGE));
        RayTraceResult blocks = shooter.world.rayTraceBlocks(start, end, false, true, false);
        if (blocks != null) {
            end = blocks.hitVec;
        }
        Entity hit = this.findEntityOnPath(shooter, epc.lockOnEntity, start, end);
        if (hit instanceof EntityPlayer && !shooter.canAttackPlayer((EntityPlayer) hit)) {
            hit = null;
        }
        if (hit != null) {
            if (epc.lockOnEntity != null && epc.lockOnEntity.isEntityAlive()) {
                if (epc.lockOnEntity == hit) {
                    epc.lockOnTicks++;
                    if (epc.lockOnTicks >= lockTicks) {
                        epc.lockOnTicks = lockTicks + persistTicks;
                    }
                } else if (epc.lockOnTicks > 0) {
                    epc.lockOnTicks--;
                } else {
                    epc.lockOnEntity = null;
                    epc.lockOnTicks = 0;
                }
            } else {
                epc.lockOnEntity = hit;
                epc.lockOnTicks = 1;
            }
        } else if (epc.lockOnEntity != null && !epc.lockOnEntity.isEntityAlive()) {
            epc.lockOnEntity = null;
            epc.lockOnTicks = 0;
        } else if (epc.lockOnTicks > 0) {
            epc.lockOnTicks--;
        } else {
            epc.lockOnEntity = null;
        }
    }

    /** GuidedMissileLauncher.findEntityOnPath: prefers the current target. */
    private Entity findEntityOnPath(EntityPlayer shooter, Entity prev, Vec3d start, Vec3d end) {
        Vec3d ray = shooter.getLookVec().scale(RailgunLock.LOCK_RANGE);
        List<Entity> list = shooter.world.getEntitiesInAABBexcluding(shooter,
                shooter.getEntityBoundingBox().expand(ray.x, ray.y, ray.z).grow(1.0D),
                GenericProjectile.BULLET_TARGETS);
        Entity best = null;
        double bestDist = 0.0D;
        for (Entity e : list) {
            AxisAlignedBB box = e.getEntityBoundingBox().grow(LOCK_ERROR);
            RayTraceResult r = box.calculateIntercept(start, end);
            if (r == null) {
                continue;
            }
            if (e == prev) {
                return e;
            }
            double d = start.squareDistanceTo(r.hitVec);
            if (best == null || d < bestDist) {
                best = e;
                bestDist = d;
            }
        }
        return best;
    }
}
