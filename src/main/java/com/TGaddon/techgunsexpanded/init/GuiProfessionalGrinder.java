package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Professional Grinder window (GuiTieredGrinder; its own class, for JEI's click area). */
public class GuiProfessionalGrinder extends GuiTieredGrinder {

    public GuiProfessionalGrinder(InventoryPlayer player, TileEntityProfessionalGrinder grinder) {
        super(player, grinder);
    }
}
