package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Upgrade Bench window (tier 1; its own class, for JEI's click area). */
public class GuiUpgradeBench extends GuiTieredUpgradeBench {

    public GuiUpgradeBench(InventoryPlayer player, TileEntityBasicUpgradeBench tile) {
        super(player, tile, tile.getMaxLevel());
    }
}
