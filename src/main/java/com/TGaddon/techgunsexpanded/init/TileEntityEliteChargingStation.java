package com.TGaddon.techgunsexpanded.init;

/** Elite Charging Station (tier 4): 4 lines, 3x the Charging Station's speed. */
public class TileEntityEliteChargingStation extends TileEntityMultiLineChargingStation {

    public static final int LINES = 4;
    public static final float SPEED = 3.0F;

    public TileEntityEliteChargingStation() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "elite_charging_station";
    }
}
