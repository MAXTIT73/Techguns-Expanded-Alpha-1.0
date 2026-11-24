package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;

/** Advanced Blast Furnace (tier 2): 2 lines, 1.5x speed: a full block model, like the Blast Furnace (BlockMultiLineFacingMachine). */
public class BlockAdvancedBlastFurnace extends BlockMultiLineFacingMachine {

    public BlockAdvancedBlastFurnace() {
        super("advanced_blast_furnace", TileEntityAdvancedBlastFurnace::new, GuiHandler.ADVANCED_BLAST_FURNACE);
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
