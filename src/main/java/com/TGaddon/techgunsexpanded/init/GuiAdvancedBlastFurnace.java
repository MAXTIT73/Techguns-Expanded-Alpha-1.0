package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Advanced Blast Furnace window (GuiMultiLineBlastFurnace, ADVANCED layout). */
public class GuiAdvancedBlastFurnace extends GuiMultiLineBlastFurnace {

    public GuiAdvancedBlastFurnace(InventoryPlayer player, TileEntityAdvancedBlastFurnace furnace) {
        super(player, furnace, BlastFurnaceLayout.ADVANCED);
    }
}
