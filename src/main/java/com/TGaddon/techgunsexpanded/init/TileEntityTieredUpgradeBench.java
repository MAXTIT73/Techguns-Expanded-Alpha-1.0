package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import techguns.tileentities.UpgradeBenchTileEnt;

/**
 * An Upgrade Bench of a given tier: Techguns' bench (UpgradeBenchTileEnt, no
 * inventory of its own) that applies upgrades only up to its tier's level.
 * Tier 1 Upgrade Bench: level 1 (steel upgrades); tier 2 is Techguns' own
 * bench, renamed Advanced Upgrade Bench: level 2 (obsidian steel); tier 3
 * Elite Upgrade Bench: level 3 (carbon).
 */
public abstract class TileEntityTieredUpgradeBench extends UpgradeBenchTileEnt {

    /** The highest upgrade level this bench applies. */
    public abstract int getMaxLevel();

    /** Registry / translation name of its block. */
    protected abstract String getBlockName();

    @Override
    public ITextComponent getDisplayName() {
        return new TextComponentTranslation("tile." + this.getBlockName() + ".name");
    }

    /** Keep the tile entity while the block stays (turning it changes only its facing). */
    @Override
    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }
}
