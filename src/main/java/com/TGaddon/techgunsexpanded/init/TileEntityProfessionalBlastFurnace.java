package com.TGaddon.techgunsexpanded.init;

/** Professional Blast Furnace (tier 3): 3 lines, 2x the Blast Furnace's speed. */
public class TileEntityProfessionalBlastFurnace extends TileEntityMultiLineBlastFurnace {

    public static final int LINES = 3;
    public static final float SPEED = 2.0F;

    public TileEntityProfessionalBlastFurnace() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "professional_blast_furnace";
    }
}
