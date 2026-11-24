package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Professional Charging Station window (GuiMultiLineChargingStation, PROFESSIONAL layout). */
public class GuiProfessionalChargingStation extends GuiMultiLineChargingStation {

    public GuiProfessionalChargingStation(InventoryPlayer player, TileEntityProfessionalChargingStation station) {
        super(player, station, ChargingStationLayout.PROFESSIONAL);
    }
}
