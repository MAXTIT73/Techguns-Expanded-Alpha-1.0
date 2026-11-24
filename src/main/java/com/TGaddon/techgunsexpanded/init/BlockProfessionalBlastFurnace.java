package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;

/** Professional Blast Furnace (tier 3): 3 lines, 2x speed: a full block model, like the Blast Furnace (BlockMultiLineFacingMachine). */
public class BlockProfessionalBlastFurnace extends BlockMultiLineFacingMachine {

    public BlockProfessionalBlastFurnace() {
        super("professional_blast_furnace", TileEntityProfessionalBlastFurnace::new, GuiHandler.PROFESSIONAL_BLAST_FURNACE);
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return true;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return true;
    }
}
