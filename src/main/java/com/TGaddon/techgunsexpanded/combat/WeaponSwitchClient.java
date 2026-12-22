package com.TGaddon.techgunsexpanded.combat;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import techguns.client.ShooterValues;

/** CLIENT ONLY. Gun animation timers for WeaponSwitchHandler (Techguns keeps them per hand, not per gun). */
final class WeaponSwitchClient {

    private WeaponSwitchClient() {
    }

    /** The new weapon doesn't play the old one's reload / recoil animation. */
    static void resetAnimations(EntityPlayer player, EnumHand hand) {
        boolean offHand = hand == EnumHand.OFF_HAND;
        ShooterValues.setReloadtime(player, offHand, 0, 0, (byte) 0);
        ShooterValues.setRecoiltime(player, offHand, 0, 0, (byte) 0);
    }

    static void startReloadAnimation(EntityPlayer player, EnumHand hand, int ms) {
        ShooterValues.setReloadtime(player, hand == EnumHand.OFF_HAND, System.currentTimeMillis() + ms, ms, (byte) 0);
    }
}
