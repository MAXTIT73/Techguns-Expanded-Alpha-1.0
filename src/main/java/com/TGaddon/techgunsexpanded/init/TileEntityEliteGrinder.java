package com.TGaddon.techgunsexpanded.init;

/** Elite Grinder: 10x the Grinder's speed (TileEntityTieredGrinder). */
public class TileEntityEliteGrinder extends TileEntityTieredGrinder {

    public static final float SPEED = 10.0F;

    public TileEntityEliteGrinder() {
        super(SPEED);
    }

    @Override
    protected String getBlockName() {
        return "elite_grinder";
    }
}
