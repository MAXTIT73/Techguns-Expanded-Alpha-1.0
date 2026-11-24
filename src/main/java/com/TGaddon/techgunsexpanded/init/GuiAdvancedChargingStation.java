package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Advanced Charging Station window (GuiMultiLineChargingStation, ADVANCED layout). */
public class GuiAdvancedChargingStation extends GuiMultiLineChargingStation {

    public GuiAdvancedChargingStation(InventoryPlayer player, TileEntityAdvancedChargingStation station) {
        super(player, station, ChargingStationLayout.ADVANCED);
    }
}
