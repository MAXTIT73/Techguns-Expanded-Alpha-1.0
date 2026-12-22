package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;

/** Professional Grinder: 4x speed; Techguns' Grinder model with the tier's colours, turned by facing. */
public class BlockProfessionalGrinder extends BlockMultiLineFacingMachine {

    public BlockProfessionalGrinder() {
        super("professional_grinder", TileEntityProfessionalGrinder::new, GuiHandler.PROFESSIONAL_GRINDER);
    }

    /** Full block, like the Grinder (its sides are open frames, but it fills the block). */
    @Override
    public boolean isFullCube(IBlockState state) {
        return true;
    }
}
