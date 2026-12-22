package com.TGaddon.techgunsexpanded.init;

/** Advanced Fabricator controller: 2 lines, 1.5x the Fabricator's speed (TileEntityMultiLineFabricator). */
public class TileEntityAdvancedFabricator extends TileEntityMultiLineFabricator {

    public static final int LINES = 2;
    public static final float SPEED = 1.5F;

    public TileEntityAdvancedFabricator() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "advanced_fabricator_controller";
    }

    @Override
    public BlockFabricatorHousing getHousingBlock() {
        return (BlockFabricatorHousing) ModBlocks.ADVANCED_FABRICATOR_HOUSING;
    }
}
