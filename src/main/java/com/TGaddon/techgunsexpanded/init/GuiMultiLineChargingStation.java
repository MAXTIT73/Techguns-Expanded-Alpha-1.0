package com.TGaddon.techgunsexpanded.init;

import net.minecraft.client.gui.Gui;
import net.minecraft.entity.player.InventoryPlayer;

/**
 * CLIENT ONLY. Multi-line Charging Station window: the Charging Station's
 * window with one slot group per line (ChargingStationLayout); each line's
 * lightning arrow fills to the right while it runs a recipe.
 */
public abstract class GuiMultiLineChargingStation extends GuiMultiLineMachine {

    protected GuiMultiLineChargingStation(InventoryPlayer player, TileEntityMultiLineChargingStation station,
                                          ChargingStationLayout layout) {
        super(new ContainerMultiLineChargingStation(player, station, layout), station, layout);
    }

    @Override
    protected void drawProgressArrow(TileEntityMultiLineMachine.Line line, int x, int y) {
        int w = line.getProgressScaled(ChargingStationLayout.ARROW_W);
        Gui.drawModalRectWithCustomSizedTexture(x, y, this.layout.arrowU, this.layout.arrowV,
                w + 1, ChargingStationLayout.ARROW_H, this.layout.textureWidth, this.layout.textureHeight);
    }
}
