package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;

/** CLIENT ONLY. Professional Fabricator window (GuiMultiLineFabricator, PROFESSIONAL layout). */
public class GuiProfessionalFabricator extends GuiMultiLineFabricator {

    public GuiProfessionalFabricator(InventoryPlayer player, TileEntityProfessionalFabricator fabricator) {
        super(player, fabricator, FabricatorLayout.PROFESSIONAL);
    }

    /** Wider than Techguns' windows can draw: the window draws its own background. */
    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        this.drawExtraWideBackground();
    }
}
