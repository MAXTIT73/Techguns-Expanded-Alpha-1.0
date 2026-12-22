package com.TGaddon.techgunsexpanded.init;

/** Advanced Fabricator Controller: 2 lines, 1.5x speed; formed with Advanced Fabricator Housings. */
public class BlockAdvancedFabricatorController extends BlockFabricatorController {

    public BlockAdvancedFabricatorController() {
        super("advanced_fabricator_controller", TileEntityAdvancedFabricator::new, GuiHandler.ADVANCED_FABRICATOR,
                () -> (BlockFabricatorHousing) ModBlocks.ADVANCED_FABRICATOR_HOUSING);
    }
}
