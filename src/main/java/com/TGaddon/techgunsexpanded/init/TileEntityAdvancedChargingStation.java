package com.TGaddon.techgunsexpanded.init;

/** Advanced Charging Station (tier 2): 2 lines, 1.5x the Charging Station's speed. */
public class TileEntityAdvancedChargingStation extends TileEntityMultiLineChargingStation {

    public static final int LINES = 2;
    public static final float SPEED = 1.5F;

    public TileEntityAdvancedChargingStation() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "advanced_charging_station";
    }
}
