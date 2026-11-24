package com.TGaddon.techgunsexpanded.init;

/** Advanced Charging Station (tier 2): 2 lines, 1.5x speed (BlockMultiLineChargingStation). */
public class BlockAdvancedChargingStation extends BlockMultiLineChargingStation {

    public BlockAdvancedChargingStation() {
        super("advanced_charging_station", TileEntityAdvancedChargingStation::new, GuiHandler.ADVANCED_CHARGING_STATION);
    }
}
