package com.TGaddon.techgunsexpanded.init;

import net.minecraft.client.gui.Gui;
import net.minecraft.entity.player.InventoryPlayer;

/**
 * CLIENT ONLY. Multi-line Blast Furnace window: one row per line
 * (BlastFurnaceLayout); each line's arrow fills to the right with the Blast
 * Furnace's red-to-yellow glow while it runs.
 */
public abstract class GuiMultiLineBlastFurnace extends GuiMultiLineMachine {

    protected GuiMultiLineBlastFurnace(InventoryPlayer player, TileEntityMultiLineBlastFurnace furnace,
                                       BlastFurnaceLayout layout) {
        super(new ContainerMultiLineBlastFurnace(player, furnace, layout), furnace, layout);
    }

    @Override
    protected void drawProgressArrow(TileEntityMultiLineMachine.Line line, int x, int y) {
        int w = line.getProgressScaled(BlastFurnaceLayout.ARROW_W);
        Gui.drawModalRectWithCustomSizedTexture(x, y, this.layout.arrowU, this.layout.arrowV,
                w + 1, BlastFurnaceLayout.ARROW_H, this.layout.textureWidth, this.layout.textureHeight);
    }
}
