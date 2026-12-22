package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Elite Fabricator window (GuiMultiLineFabricator, ELITE layout). */
public class GuiEliteFabricator extends GuiMultiLineFabricator {

    public GuiEliteFabricator(InventoryPlayer player, TileEntityEliteFabricator fabricator) {
        super(player, fabricator, FabricatorLayout.ELITE);
    }

    /** Wider than Techguns' windows can draw: the window draws its own background. */
    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        this.drawExtraWideBackground();
    }
}
