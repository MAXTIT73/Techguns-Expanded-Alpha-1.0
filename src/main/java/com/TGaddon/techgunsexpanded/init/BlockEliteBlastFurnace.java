package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;

/** Elite Blast Furnace (tier 4): 4 lines, 3x speed: a full block model, like the Blast Furnace (BlockMultiLineFacingMachine). */
public class BlockEliteBlastFurnace extends BlockMultiLineFacingMachine {

    public BlockEliteBlastFurnace() {
        super("elite_blast_furnace", TileEntityEliteBlastFurnace::new, GuiHandler.ELITE_BLAST_FURNACE);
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
