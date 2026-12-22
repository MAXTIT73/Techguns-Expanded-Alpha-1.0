package com.TGaddon.techgunsexpanded.init;

/** Upgrade Bench (tier 1, light blue): level 1 upgrades only. */
public class TileEntityBasicUpgradeBench extends TileEntityTieredUpgradeBench {

    public static final int MAX_LEVEL = 1;

    @Override
    public int getMaxLevel() {
        return MAX_LEVEL;
    }

    @Override
    protected String getBlockName() {
        return "upgrade_bench";
    }
}
