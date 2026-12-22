package com.TGaddon.techgunsexpanded.weapons;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import techguns.api.damagesystem.DamageType;
import techguns.entities.projectiles.EnumBulletFirePos;
import techguns.items.guns.GenericGun;
import techguns.items.guns.IProjectileFactory;

/**
 * Railgun slug from Homing Railgun Ammo. Fired with a lock (see
 * ItemRailgunSniperRifle), it starts straight at the target, ignoring spread,
 * and every tick turns to the target's centre at full speed, so it hits as
 * long as nothing solid is in the way. Without a lock, or once the target is
 * dead or gone, it flies as a normal slug. The target goes to the client with
 * the spawn data, so the client's copy of the slug (its trail) homes too.
 */
public class HomingRailgunProjectile extends RailgunProjectile {

    private Entity target;

    public HomingRailgunProjectile(World world, EntityLivingBase p, float damage, float speed, int ttl,
                                   float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
                                   float penetration, boolean blockdamage, EnumBulletFirePos firePos) {
        super(world, p, damage, speed, ttl, spread, dmgDropStart, dmgDropEnd, dmgMin, penetration, blockdamage,
                firePos);
    }

    public HomingRailgunProjectile(World world) {
        super(world);
    }

    public void setTarget(Entity target) {
        this.target = target;
        this.steer();
    }

    private boolean steer() {
        if (this.target == null) {
            return false;
        }
        if (this.target.isDead || this.target.world != this.world) {
            this.target = null;
            return false;
        }
        Vec3d aim = new Vec3d(this.target.posX, this.target.posY + this.target.height * 0.5D, this.target.posZ);
        Vec3d dir = aim.subtract(this.posX, this.posY, this.posZ);
        double len = dir.lengthVector();
        double speed = Math.sqrt(this.motionX * this.motionX + this.motionY * this.motionY
                + this.motionZ * this.motionZ);
        if (len < 1.0E-4D || speed < 1.0E-4D) {
            return false;
        }
        dir = dir.scale(speed / len);
        this.motionX = dir.x;
        this.motionY = dir.y;
        this.motionZ = dir.z;
        float h = MathHelper.sqrt(dir.x * dir.x + dir.z * dir.z);
        this.rotationYaw = (float) (MathHelper.atan2(dir.x, dir.z) * (180D / Math.PI));
        this.rotationPitch = (float) (MathHelper.atan2(dir.y, h) * (180D / Math.PI));
        return true;
    }

    @Override
    public void onUpdate() {
        this.steer();
        super.onUpdate();
    }

    @Override
    public void writeSpawnData(ByteBuf buffer) {
        super.writeSpawnData(buffer);
        buffer.writeInt(this.target != null ? this.target.getEntityId() : -1);
    }

    @Override
    public void readSpawnData(ByteBuf buffer) {
        super.readSpawnData(buffer);
        int id = buffer.readInt();
        this.target = id >= 0 ? this.world.getEntityByID(id) : null;
    }

    public static class Factory implements IProjectileFactory<RailgunProjectile> {

        /** Set by ItemRailgunSniperRifle around the projectile's creation (server thread). */
        static Entity pendingTarget;

        @Override
        public RailgunProjectile createProjectile(GenericGun gun, World world, EntityLivingBase p, float damage,
                float speed, int ttl, float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
                float penetration, boolean blockdamage, EnumBulletFirePos firePos, float radius, double gravity) {
            RailgunProjectile.Factory.sendMuzzleFx(p, firePos);
            HomingRailgunProjectile proj = new HomingRailgunProjectile(world, p, damage, speed, ttl, spread,
                    dmgDropStart, dmgDropEnd, dmgMin, penetration, blockdamage, firePos);
            if (pendingTarget != null) {
                proj.setTarget(pendingTarget);
            }
            return proj;
        }

        @Override
        public DamageType getDamageType() {
            return DamageType.PROJECTILE;
        }
    }
}
