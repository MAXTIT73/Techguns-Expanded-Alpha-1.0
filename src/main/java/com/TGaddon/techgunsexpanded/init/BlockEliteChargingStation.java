package com.TGaddon.techgunsexpanded.init;

/** Elite Charging Station (tier 4): 4 lines, 3x speed (BlockMultiLineChargingStation). */
public class BlockEliteChargingStation extends BlockMultiLineChargingStation {

    public BlockEliteChargingStation() {
        super("elite_charging_station", TileEntityEliteChargingStation::new, GuiHandler.ELITE_CHARGING_STATION);
    }
}
