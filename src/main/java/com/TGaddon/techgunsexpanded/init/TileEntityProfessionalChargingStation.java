package com.TGaddon.techgunsexpanded.init;

/** Professional Charging Station (tier 3): 3 lines, 2x the Charging Station's speed. */
public class TileEntityProfessionalChargingStation extends TileEntityMultiLineChargingStation {

    public static final int LINES = 3;
    public static final float SPEED = 2.0F;

    public TileEntityProfessionalChargingStation() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "professional_charging_station";
    }
}
