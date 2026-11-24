package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Professional Blast Furnace window (GuiMultiLineBlastFurnace, PROFESSIONAL layout). */
public class GuiProfessionalBlastFurnace extends GuiMultiLineBlastFurnace {

    public GuiProfessionalBlastFurnace(InventoryPlayer player, TileEntityProfessionalBlastFurnace furnace) {
        super(player, furnace, BlastFurnaceLayout.PROFESSIONAL);
    }
}
