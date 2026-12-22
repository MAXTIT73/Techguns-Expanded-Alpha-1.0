package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Advanced Fabricator window (GuiMultiLineFabricator, ADVANCED layout). */
public class GuiAdvancedFabricator extends GuiMultiLineFabricator {

    public GuiAdvancedFabricator(InventoryPlayer player, TileEntityAdvancedFabricator fabricator) {
        super(player, fabricator, FabricatorLayout.ADVANCED);
    }
}
