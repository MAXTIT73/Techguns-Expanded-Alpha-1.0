package com.TGaddon.techgunsexpanded.weapons;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import techguns.api.damagesystem.DamageType;
import techguns.entities.projectiles.EnumBulletFirePos;
import techguns.items.guns.GenericGun;
import techguns.items.guns.IProjectileFactory;
import techguns.items.guns.ammo.DamageModifier;

/**
 * Antimatter Railgun Bullet: the normal railgun slug with twice the damage
 * (and twice the minimum damage after drop-off). Through Techguns'
 * DamageModifier, so the gun's tooltip shows the damage +100% while loaded.
 */
public class AntimatterRailgunFactory implements IProjectileFactory<RailgunProjectile> {

    public static final float DAMAGE_MULT = 2.0F;

    private final DamageModifier mod = new DamageModifier().setDmg(DAMAGE_MULT, 0.0F);

    @Override
    public DamageModifier getDamageModifier() {
        return this.mod;
    }

    @Override
    public RailgunProjectile createProjectile(GenericGun gun, World world, EntityLivingBase p, float damage,
            float speed, int ttl, float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
            float penetration, boolean blockdamage, EnumBulletFirePos firePos, float radius, double gravity) {
        RailgunProjectile.Factory.sendMuzzleFx(p, firePos);
        return new RailgunProjectile(world, p, this.mod.getDamage(damage), speed, ttl, spread, dmgDropStart,
                dmgDropEnd, this.mod.getDamage(dmgMin), penetration, blockdamage, firePos);
    }

    @Override
    public DamageType getDamageType() {
        return DamageType.PROJECTILE;
    }
}
