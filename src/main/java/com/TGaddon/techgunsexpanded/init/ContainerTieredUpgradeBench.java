package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import techguns.gui.containers.UpgradeBenchContainer;
import techguns.tileentities.UpgradeBenchTileEnt;
import techguns.tileentities.operation.UpgradeBenchRecipes;
import techguns.tileentities.operation.UpgradeBenchRecipes.UpgradeBenchRecipe;

/**
 * Techguns' Upgrade Bench container that refuses upgrades above the bench's
 * level: the armor and the upgrade still go in, but no result comes out (and
 * nothing costs XP). Used by all three benches, Techguns' own (Advanced,
 * level 2) included.
 */
public class ContainerTieredUpgradeBench extends UpgradeBenchContainer {

    /** Advanced Upgrade Bench = Techguns' own bench. */
    public static final int ADVANCED_MAX_LEVEL = 2;

    private final int maxLevel;

    /** Level of the upgrade in the slot when it is too high for this bench, else 0 (for the window). */
    private int blockedLevel = 0;

    public ContainerTieredUpgradeBench(InventoryPlayer player, UpgradeBenchTileEnt tile, int maxLevel) {
        super(player, tile);
        this.maxLevel = maxLevel;
    }

    /** Techguns' own bench (Advanced Upgrade Bench). */
    public static ContainerTieredUpgradeBench advanced(InventoryPlayer player, UpgradeBenchTileEnt tile) {
        return new ContainerTieredUpgradeBench(player, tile, ADVANCED_MAX_LEVEL);
    }

    /** Our benches: the tile's own level. */
    public static ContainerTieredUpgradeBench of(InventoryPlayer player, TileEntityTieredUpgradeBench tile) {
        return new ContainerTieredUpgradeBench(player, tile, tile.getMaxLevel());
    }

    public int getMaxLevel() {
        return this.maxLevel;
    }

    /** The upgrade's level if this bench can't apply it, else 0. */
    public int getBlockedLevel() {
        return this.blockedLevel;
    }

    private UpgradeBenchRecipe currentRecipe() {
        return UpgradeBenchRecipes.getUpgradeRecipeFor(this.inputSlots.getStackInSlot(0),
                this.inputSlots.getStackInSlot(1));
    }

    /**
     * The bench tier an upgrade needs: its level (steel 1, obsidian steel 2,
     * carbon 3), except the HUD Targeting System and the Predictive Targeting
     * System: Elite Upgrade Bench only.
     */
    public static int requiredTier(UpgradeBenchRecipe r) {
        if (r.getEnch() == com.TGaddon.techgunsexpanded.hud.HudTargeting.HUD_TARGETING) {
            return com.TGaddon.techgunsexpanded.hud.HudTargeting.BENCH_TIER;
        }
        if (r.getEnch() == com.TGaddon.techgunsexpanded.hud.PredictiveTargeting.PREDICTIVE_TARGETING) {
            return com.TGaddon.techgunsexpanded.hud.HudTargeting.BENCH_TIER;
        }
        return r.getLevel();
    }

    @Override
    public void updateOutput() {
        super.updateOutput();
        UpgradeBenchRecipe r = this.currentRecipe();
        if (r != null && this.maxLevel > 0 && requiredTier(r) > this.maxLevel) {
            this.blockedLevel = requiredTier(r);
            this.outputSlot.setInventorySlotContents(0, ItemStack.EMPTY);
            this.xp_needed = 0;
        } else {
            this.blockedLevel = 0;
        }
    }

    @Override
    public int calculateXPCost(UpgradeBenchRecipe r) {
        if (this.maxLevel > 0 && requiredTier(r) > this.maxLevel) {
            return 0;
        }
        return super.calculateXPCost(r);
    }
}
