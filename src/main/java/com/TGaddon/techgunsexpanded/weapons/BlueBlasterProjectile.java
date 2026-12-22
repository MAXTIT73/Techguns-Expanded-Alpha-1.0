package com.TGaddon.techgunsexpanded.weapons;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import techguns.Techguns;
import techguns.api.damagesystem.DamageType;
import techguns.entities.projectiles.BlasterProjectile;
import techguns.entities.projectiles.EnumBulletFirePos;
import techguns.items.guns.IProjectileFactory;
import techguns.items.guns.GenericGun;

/**
 * Blaster Rifle MK2 bolt: Techguns' BlasterProjectile (same flight, damage,
 * energy damage type) drawn blue (RenderBlueBlasterProjectile) and with the
 * blue impact effect (IMPACT_FX, particles/blaster_mk2_fx.txt) instead of
 * the red "LaserGunImpact".
 */
public class BlueBlasterProjectile extends BlasterProjectile {

    /** Blue copy of Techguns' "LaserGunImpact". */
    public static final String IMPACT_FX = "BlueBlasterImpact";

    public BlueBlasterProjectile(World world) {
        super(world);
    }

    public BlueBlasterProjectile(World world, EntityLivingBase shooter, float damage, float speed, int ttl,
                                 float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
                                 float penetration, boolean blockdamage, EnumBulletFirePos firePos) {
        super(world, shooter, damage, speed, ttl, spread, dmgDropStart, dmgDropEnd, dmgMin, penetration,
                blockdamage, firePos);
    }

    @Override
    protected void hitBlock(RayTraceResult rayTraceResult) {
        // As BlasterProjectile, with the blue effect (no-op on the server proxy).
        Techguns.proxy.createFX(IMPACT_FX, this.world, rayTraceResult.hitVec.x, rayTraceResult.hitVec.y,
                rayTraceResult.hitVec.z, 0, 0, 0);
    }

    public static class Factory implements IProjectileFactory<BlueBlasterProjectile> {

        @Override
        public BlueBlasterProjectile createProjectile(GenericGun gun, World world, EntityLivingBase p, float damage,
                float speed, int ttl, float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
                float penetration, boolean blockdamage, EnumBulletFirePos firePos, float radius, double gravity) {
            return new BlueBlasterProjectile(world, p, damage, speed, ttl, spread, dmgDropStart, dmgDropEnd, dmgMin,
                    penetration, blockdamage, firePos);
        }

        @Override
        public DamageType getDamageType() {
            return DamageType.ENERGY;
        }
    }
}
