package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Elite Grinder window (GuiTieredGrinder; its own class, for JEI's click area). */
public class GuiEliteGrinder extends GuiTieredGrinder {

    public GuiEliteGrinder(InventoryPlayer player, TileEntityEliteGrinder grinder) {
        super(player, grinder);
    }
}
