package com.TGaddon.techgunsexpanded.init;

/** Advanced Grinder: 2x the Grinder's speed (TileEntityTieredGrinder). */
public class TileEntityAdvancedGrinder extends TileEntityTieredGrinder {

    public static final float SPEED = 2.0F;

    public TileEntityAdvancedGrinder() {
        super(SPEED);
    }

    @Override
    protected String getBlockName() {
        return "advanced_grinder";
    }
}
