package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;

/** Elite Grinder: 10x speed; Techguns' Grinder model with the tier's colours, turned by facing. */
public class BlockEliteGrinder extends BlockMultiLineFacingMachine {

    public BlockEliteGrinder() {
        super("elite_grinder", TileEntityEliteGrinder::new, GuiHandler.ELITE_GRINDER);
    }

    /** Full block, like the Grinder (its sides are open frames, but it fills the block). */
    @Override
    public boolean isFullCube(IBlockState state) {
        return true;
    }
}
