package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Advanced Grinder window (GuiTieredGrinder; its own class, for JEI's click area). */
public class GuiAdvancedGrinder extends GuiTieredGrinder {

    public GuiAdvancedGrinder(InventoryPlayer player, TileEntityAdvancedGrinder grinder) {
        super(player, grinder);
    }
}
