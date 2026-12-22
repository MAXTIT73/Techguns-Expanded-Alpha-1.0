package com.TGaddon.techgunsexpanded.init;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import techguns.gui.PoweredTileEntGui;

/**
 * CLIENT ONLY. Tiered Grinder window (ContainerTieredGrinder): 2 x 2 inputs,
 * the Grinder's two converging arrows, 4 x 4 outputs. The arrows are drawn in
 * the foreground layer (the background method cannot call super here).
 */
public abstract class GuiTieredGrinder extends PoweredTileEntGui {

    public static final ResourceLocation TEXTURE =
            new ResourceLocation(TechgunsExpanded.MODID, "textures/gui/tiered_grinder_gui.png");
    /** The arrow sprite in the texture (the Grinder's, moved below the taller window). */
    private static final int ARROW_U = 0;
    private static final int ARROW_V = 190;

    protected final TileEntityTieredGrinder grinder;

    protected GuiTieredGrinder(InventoryPlayer player, TileEntityTieredGrinder grinder) {
        super(new ContainerTieredGrinder(player, grinder), grinder);
        this.grinder = grinder;
        this.tex = TEXTURE;
        this.xSize = ContainerTieredGrinder.WIDTH;
        this.ySize = ContainerTieredGrinder.HEIGHT;
        this.upgradeSlotX = ContainerTieredGrinder.UPGRADE_X - 1;
        this.upgradeSlotY = ContainerTieredGrinder.UPGRADE_Y - 1;
    }

    /** GrinderGui's arrows: two halves growing towards each other. */
    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        if (this.grinder.isWorking()) {
            this.mc.getTextureManager().bindTexture(TEXTURE);
            net.minecraft.client.renderer.GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            int x = ContainerTieredGrinder.ARROW_X;
            int y = ContainerTieredGrinder.ARROW_Y;
            int i1 = this.grinder.getProgressScaled(21);
            this.drawTexturedModalRect(x, y, ARROW_U, ARROW_V, i1 + 1, 22);
            int i2 = 20 - i1;
            this.drawTexturedModalRect(x + 20 + i2, y, ARROW_U + i2, ARROW_V, i1 + 1, 22);
        }
        super.drawGuiContainerForegroundLayer(mouseX, mouseY);
    }
}
