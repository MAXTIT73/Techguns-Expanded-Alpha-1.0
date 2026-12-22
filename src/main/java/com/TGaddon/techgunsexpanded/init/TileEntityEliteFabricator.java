package com.TGaddon.techgunsexpanded.init;

/** Elite Fabricator controller: 4 lines, 3.0x the Fabricator's speed (TileEntityMultiLineFabricator). */
public class TileEntityEliteFabricator extends TileEntityMultiLineFabricator {

    public static final int LINES = 4;
    public static final float SPEED = 3.0F;

    public TileEntityEliteFabricator() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "elite_fabricator_controller";
    }

    @Override
    public BlockFabricatorHousing getHousingBlock() {
        return (BlockFabricatorHousing) ModBlocks.ELITE_FABRICATOR_HOUSING;
    }
}
