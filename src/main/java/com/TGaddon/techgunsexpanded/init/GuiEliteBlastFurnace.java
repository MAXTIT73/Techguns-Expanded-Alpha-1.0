package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Elite Blast Furnace window (GuiMultiLineBlastFurnace, ELITE layout). */
public class GuiEliteBlastFurnace extends GuiMultiLineBlastFurnace {

    public GuiEliteBlastFurnace(InventoryPlayer player, TileEntityEliteBlastFurnace furnace) {
        super(player, furnace, BlastFurnaceLayout.ELITE);
    }
}
