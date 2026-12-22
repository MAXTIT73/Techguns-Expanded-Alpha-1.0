package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import techguns.tileentities.UpgradeBenchTileEnt;

/**
 * Upgrade Bench block: Techguns' bench model (upgrade_bench.json) with the
 * tier's colour instead of green, 13/16 high like Techguns' bench, turned by facing.
 */
public class BlockTieredUpgradeBench extends BlockMultiLineFacingMachine {

    public BlockTieredUpgradeBench(String name,
                                   java.util.function.Supplier<? extends TileEntityTieredUpgradeBench> tile,
                                   int guiId) {
        super(name, tile, guiId);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
        return UpgradeBenchTileEnt.BLOCK_BB;
    }
}
