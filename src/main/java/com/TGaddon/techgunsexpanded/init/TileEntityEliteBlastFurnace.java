package com.TGaddon.techgunsexpanded.init;

/** Elite Blast Furnace (tier 4): 4 lines, 3x the Blast Furnace's speed. */
public class TileEntityEliteBlastFurnace extends TileEntityMultiLineBlastFurnace {

    public static final int LINES = 4;
    public static final float SPEED = 3.0F;

    public TileEntityEliteBlastFurnace() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "elite_blast_furnace";
    }
}
