package com.TGaddon.techgunsexpanded.weapons;

import java.util.Map;
import java.util.WeakHashMap;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import techguns.capabilities.TGExtendedPlayer;
import techguns.items.guns.GenericGun;
import techguns.items.guns.ProjectileSelector;

/**
 * Blaster Rifle MK2: Techguns' Blaster Rifle with a fractional fire delay.
 *
 * Techguns counts the delay between shots in whole ticks (the Blaster Rifle:
 * 5). Twice the fire rate is 2.5 ticks, so the MK2 alternates 3 and 2 ticks
 * between shots - on average exactly twice as fast. The alternation is kept
 * per player and hand, on each side separately (both sides fire the same
 * sequence of shots, so they stay in step).
 */
public class ItemBlasterRifleMk2 extends GenericGun {

    /** Fire delays after successive shots (ticks): average 2.5. */
    private static final int[] FIRE_DELAYS = {3, 2};

    private final Map<EntityPlayer, int[]> shotCounters = new WeakHashMap<>();

    public ItemBlasterRifleMk2(String name, ProjectileSelector projectiles, int clipsize, int reloadtime,
                               float damage, SoundEvent firesound, SoundEvent reloadsound, int ttl,
                               float accuracy) {
        // Not in Techguns' gun list (that list is only used for Techguns' own
        // generated JSON files and recipes).
        super(false, name, projectiles, false, FIRE_DELAYS[0], clipsize, reloadtime, damage, firesound,
                reloadsound, ttl, accuracy);
    }

    @Override
    public void shootGunPrimary(ItemStack stack, World world, EntityPlayer player, boolean zooming, EnumHand hand,
                                Entity target) {
        TGExtendedPlayer props = TGExtendedPlayer.get(player);
        boolean ready = props != null && props.getFireDelay(hand) <= 0 && this.getCurrentAmmo(stack) > 0;
        super.shootGunPrimary(stack, world, player, zooming, hand, target);
        // A shot was fired: Techguns has just set the delay to FIRE_DELAYS[0].
        if (ready && props.getFireDelay(hand) == FIRE_DELAYS[0]) {
            int[] counters = this.shotCounters.computeIfAbsent(player, p -> new int[2]);
            int h = hand == EnumHand.MAIN_HAND ? 0 : 1;
            props.setFireDelay(hand, FIRE_DELAYS[counters[h] % FIRE_DELAYS.length]);
            counters[h]++;
        }
    }
}
