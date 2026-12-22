package com.TGaddon.techgunsexpanded.init;

/** Professional Fabricator controller: 3 lines, 2.0x the Fabricator's speed (TileEntityMultiLineFabricator). */
public class TileEntityProfessionalFabricator extends TileEntityMultiLineFabricator {

    public static final int LINES = 3;
    public static final float SPEED = 2.0F;

    public TileEntityProfessionalFabricator() {
        super(LINES, SPEED);
    }

    @Override
    protected String getBlockName() {
        return "professional_fabricator_controller";
    }

    @Override
    public BlockFabricatorHousing getHousingBlock() {
        return (BlockFabricatorHousing) ModBlocks.PROFESSIONAL_FABRICATOR_HOUSING;
    }
}
