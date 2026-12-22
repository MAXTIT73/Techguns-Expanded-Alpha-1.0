package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Elite Upgrade Bench window (tier 3; its own class, for JEI's click area). */
public class GuiEliteUpgradeBench extends GuiTieredUpgradeBench {

    public GuiEliteUpgradeBench(InventoryPlayer player, TileEntityEliteUpgradeBench tile) {
        super(player, tile, tile.getMaxLevel());
    }
}
