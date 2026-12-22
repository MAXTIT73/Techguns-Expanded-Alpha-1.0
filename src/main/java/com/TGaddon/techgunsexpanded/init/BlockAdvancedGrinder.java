package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;

/** Advanced Grinder: 2x speed; Techguns' Grinder model with the tier's colours, turned by facing. */
public class BlockAdvancedGrinder extends BlockMultiLineFacingMachine {

    public BlockAdvancedGrinder() {
        super("advanced_grinder", TileEntityAdvancedGrinder::new, GuiHandler.ADVANCED_GRINDER);
    }

    /** Full block, like the Grinder (its sides are open frames, but it fills the block). */
    @Override
    public boolean isFullCube(IBlockState state) {
        return true;
    }
}
