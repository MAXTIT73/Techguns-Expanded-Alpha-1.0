package com.TGaddon.techgunsexpanded.init;

/** Professional Grinder: 4x the Grinder's speed (TileEntityTieredGrinder). */
public class TileEntityProfessionalGrinder extends TileEntityTieredGrinder {

    public static final float SPEED = 4.0F;

    public TileEntityProfessionalGrinder() {
        super(SPEED);
    }

    @Override
    protected String getBlockName() {
        return "professional_grinder";
    }
}
