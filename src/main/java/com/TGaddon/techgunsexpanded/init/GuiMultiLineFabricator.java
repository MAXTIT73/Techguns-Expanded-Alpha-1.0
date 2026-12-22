package com.TGaddon.techgunsexpanded.init;

import net.minecraft.client.gui.Gui;
import net.minecraft.entity.player.InventoryPlayer;

/**
 * CLIENT ONLY. Multi-line Fabricator window: one row per line
 * (FabricatorLayout); each line's arrow fills to the right while it runs.
 */
public abstract class GuiMultiLineFabricator extends GuiMultiLineMachine {

    protected GuiMultiLineFabricator(InventoryPlayer player, TileEntityMultiLineFabricator fabricator,
                                     FabricatorLayout layout) {
        super(new ContainerMultiLineFabricator(player, fabricator, layout), fabricator, layout);
    }

    @Override
    protected void drawProgressArrow(TileEntityMultiLineMachine.Line line, int x, int y) {
        int w = line.getProgressScaled(FabricatorLayout.ARROW_W);
        Gui.drawModalRectWithCustomSizedTexture(x, y, this.layout.arrowU, this.layout.arrowV,
                w + 1, FabricatorLayout.ARROW_H, this.layout.textureWidth, this.layout.textureHeight);
    }
}
