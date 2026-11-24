package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Elite Charging Station window (GuiMultiLineChargingStation, ELITE layout). */
public class GuiEliteChargingStation extends GuiMultiLineChargingStation {

    public GuiEliteChargingStation(InventoryPlayer player, TileEntityEliteChargingStation station) {
        super(player, station, ChargingStationLayout.ELITE);
    }
}
