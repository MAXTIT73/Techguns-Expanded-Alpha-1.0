package com.TGaddon.techgunsexpanded.init;

/** Elite Fabricator Controller: 4 lines, 3.0x speed; formed with Elite Fabricator Housings. */
public class BlockEliteFabricatorController extends BlockFabricatorController {

    public BlockEliteFabricatorController() {
        super("elite_fabricator_controller", TileEntityEliteFabricator::new, GuiHandler.ELITE_FABRICATOR,
                () -> (BlockFabricatorHousing) ModBlocks.ELITE_FABRICATOR_HOUSING);
    }
}
