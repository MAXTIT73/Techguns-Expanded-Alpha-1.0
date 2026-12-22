package com.TGaddon.techgunsexpanded.weapons;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import techguns.entities.projectiles.EnumBulletFirePos;
import techguns.items.guns.GenericGun;
import techguns.items.guns.ProjectileSelector;

/**
 * Railgun Sniper Rifle: a GenericGun with the Homing Railgun Ammo lock-on.
 *
 * Loaded with Homing ammo, in the scope, holding Shift: the right mouse
 * button no longer leaves the scope; holding it locks on to the target
 * (RailgunLockClient, the Grim Reaper's lock HUD and beeps). A shot fired
 * while locked flies to the target (HomingRailgunProjectile); without a lock
 * the slug is a normal one.
 */
public class ItemRailgunSniperRifle extends GenericGun {

    public ItemRailgunSniperRifle(String name, ProjectileSelector projectiles, boolean semiAuto, int minFiretime,
                                  int clipsize, int reloadtime, float damage, SoundEvent firesound,
                                  SoundEvent reloadsound, int ttl, float accuracy) {
        super(false, name, projectiles, semiAuto, minFiretime, clipsize, reloadtime, damage, firesound,
                reloadsound, ttl, accuracy);
    }

    public boolean isHomingLoaded(ItemStack stack) {
        return ModWeapons.VARIANT_HOMING.equals(this.getCurrentAmmoVariantKey(stack));
    }

    /** Client only: right click toggles the scope - except while locking on. */
    @Override
    public boolean gunSecondaryAction(EntityPlayer player, ItemStack stack) {
        if (player.world.isRemote && player.isSneaking() && this.isZooming() && this.isHomingLoaded(stack)) {
            return true;
        }
        return super.gunSecondaryAction(player, stack);
    }

    /** Server: a homing slug gets the target the shooter's client locked on to. */
    @Override
    protected void spawnProjectile(World world, EntityLivingBase player, ItemStack stack, float spread,
                                   float offset, float damagebonus, EnumBulletFirePos firePos, Entity target) {
        Entity t = target;
        if (t == null && this.isHomingLoaded(stack) && player instanceof EntityPlayer) {
            t = RailgunLock.getTarget((EntityPlayer) player);
        }
        HomingRailgunProjectile.Factory.pendingTarget = this.isHomingLoaded(stack) ? t : null;
        try {
            super.spawnProjectile(world, player, stack, spread, offset, damagebonus, firePos, target);
        } finally {
            HomingRailgunProjectile.Factory.pendingTarget = null;
        }
    }
}
