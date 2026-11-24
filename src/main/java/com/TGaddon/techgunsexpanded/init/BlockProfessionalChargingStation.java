package com.TGaddon.techgunsexpanded.init;

/** Professional Charging Station (tier 3): 3 lines, 2x speed (BlockMultiLineChargingStation). */
public class BlockProfessionalChargingStation extends BlockMultiLineChargingStation {

    public BlockProfessionalChargingStation() {
        super("professional_charging_station", TileEntityProfessionalChargingStation::new, GuiHandler.PROFESSIONAL_CHARGING_STATION);
    }
}
