package com.TGaddon.techgunsexpanded.init;

import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import techguns.gui.UpgradeBenchGui;
import techguns.tileentities.UpgradeBenchTileEnt;

/**
 * CLIENT ONLY. Techguns' Upgrade Bench window on a tiered container
 * (ContainerTieredUpgradeBench): when the upgrade is above the bench's level
 * a red line under the slots names the bench that is needed. Also used for
 * Techguns' own bench (Advanced Upgrade Bench, level 2).
 */
public class GuiTieredUpgradeBench extends UpgradeBenchGui {

    /** Red, as the anvil's "too expensive". */
    private static final int RED = 16736352;

    public GuiTieredUpgradeBench(InventoryPlayer player, UpgradeBenchTileEnt tile, int maxLevel) {
        super(player, tile);
        // Techguns' window makes its own container: swap in ours before the
        // window opens (initGui hands this.inventorySlots to the player).
        this.inventorySlots = new ContainerTieredUpgradeBench(player, tile, maxLevel);
        this.container = (ContainerTieredUpgradeBench) this.inventorySlots;
    }

    /** Techguns' own bench. */
    public static GuiTieredUpgradeBench advanced(InventoryPlayer player, UpgradeBenchTileEnt tile) {
        return new GuiTieredUpgradeBench(player, tile, ContainerTieredUpgradeBench.ADVANCED_MAX_LEVEL);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        super.drawGuiContainerForegroundLayer(mouseX, mouseY);
        int level = ((ContainerTieredUpgradeBench) this.container).getBlockedLevel();
        if (level > 0) {
            String s = I18n.format("gui.techguns_expanded.upgrade_bench.requires", I18n.format(benchFor(level)));
            this.drawXPText(s, this.xSize / 2 - this.fontRenderer.getStringWidth(s) / 2, 65, RED);
        }
    }

    /** Translation key of the lowest bench that applies an upgrade of this level. */
    private static String benchFor(int level) {
        if (level <= 1) {
            return "tile.upgrade_bench.name";
        }
        if (level == 2) {
            return "tile.techguns.simplemachine2.9.name";
        }
        return "tile.elite_upgrade_bench.name";
    }
}
