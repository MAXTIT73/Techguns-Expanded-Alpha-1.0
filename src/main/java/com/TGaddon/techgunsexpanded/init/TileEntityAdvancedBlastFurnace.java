package com.TGaddon.techgunsexpanded.init;

/** Advanced Blast Furnace (tier 2): 2 lines, 1.5x the Blast Furnace's speed. */
public class TileEntityAdvancedBlastFurnace extends TileEntityMultiLineBlastFurnace {

    public static final int LINES = 2;
    public static final float SPEED = 1.5F;

    public TileEntityAdvancedBlastFurnace() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "advanced_blast_furnace";
    }
}
