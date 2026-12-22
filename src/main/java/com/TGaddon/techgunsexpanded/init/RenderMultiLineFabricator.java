package com.TGaddon.techgunsexpanded.init;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import techguns.client.models.machines.ModelFabricator;
import techguns.client.models.machines.ModelMachine;

/**
 * CLIENT ONLY. Techguns' RenderFabricator for a tiered Fabricator: the formed
 * machine (Techguns' model with the tier's texture) and the item on its table
 * (from the first line that is working).
 */
public class RenderMultiLineFabricator extends TileEntitySpecialRenderer<TileEntityMultiLineFabricator> {

    private final ModelMachine model = new ModelFabricator();
    private final ResourceLocation texture;
    private EntityItem entItem;

    public RenderMultiLineFabricator(String textureName) {
        this.texture = new ResourceLocation(TechgunsExpanded.MODID, "textures/blocks/" + textureName + ".png");
    }

    @Override
    public void render(TileEntityMultiLineFabricator te, double x, double y, double z, float partialTicks,
                       int destroyStage, float alpha) {
        if (te == null || !te.isFormed()) {
            return;
        }
        float progress = te.displayProgress();
        EnumFacing direction = te.getMultiblockDirection();

        GlStateManager.pushMatrix();
        GlStateManager.translate(x + 0.5D, y + 1.5D, z + 0.5D);
        GlStateManager.pushMatrix();
        GlStateManager.rotate(180F, 0.0F, 0.0F, 1.0F);
        int dir = direction != null ? direction.getHorizontalIndex() : 0;
        GlStateManager.rotate(180.0F + dir * 90.0F, 0.0F, 1.0F, 0.0F);

        Minecraft.getMinecraft().renderEngine.bindTexture(this.texture);
        this.model.render(null, 0f, 0f, 0f, 0f, 0f, 0.0625f, progress);

        ItemStack itemStack = te.displayItem().copy();
        if (!itemStack.isEmpty()) {
            itemStack.setCount(1);
            if (this.entItem == null || this.entItem.world != te.getWorld()) {
                this.entItem = new EntityItem(te.getWorld(), x, y, z, itemStack);
            } else {
                this.entItem.setItem(itemStack);
            }
            this.entItem.hoverStart = 0.0F;
            GlStateManager.pushMatrix();
            GlStateManager.rotate(90, 1, 0, 0);
            Minecraft.getMinecraft().getRenderManager().renderEntity(this.entItem, -0.5f, 0f, -0.6f, 93.5F,
                    0.0f, false);
            GlStateManager.popMatrix();
        }
        GlStateManager.popMatrix();
        GlStateManager.popMatrix();
    }
}
