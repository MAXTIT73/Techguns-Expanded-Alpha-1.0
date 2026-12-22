package com.TGaddon.techgunsexpanded.init;

/** Professional Fabricator Controller: 3 lines, 2.0x speed; formed with Professional Fabricator Housings. */
public class BlockProfessionalFabricatorController extends BlockFabricatorController {

    public BlockProfessionalFabricatorController() {
        super("professional_fabricator_controller", TileEntityProfessionalFabricator::new, GuiHandler.PROFESSIONAL_FABRICATOR,
                () -> (BlockFabricatorHousing) ModBlocks.PROFESSIONAL_FABRICATOR_HOUSING);
    }
}
