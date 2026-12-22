package com.TGaddon.techgunsexpanded.init;

/** Elite Upgrade Bench (tier 3, purple): upgrades up to level 3. */
public class TileEntityEliteUpgradeBench extends TileEntityTieredUpgradeBench {

    public static final int MAX_LEVEL = 3;

    @Override
    public int getMaxLevel() {
        return MAX_LEVEL;
    }

    @Override
    protected String getBlockName() {
        return "elite_upgrade_bench";
    }
}
