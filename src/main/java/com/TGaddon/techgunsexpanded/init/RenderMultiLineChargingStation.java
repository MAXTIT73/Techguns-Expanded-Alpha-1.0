package com.TGaddon.techgunsexpanded.init;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms.TransformType;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.ItemStack;

/**
 * CLIENT ONLY. Techguns' RenderChargingStation for several lines: the items
 * being charged hover over the station's pad - one in the middle, or several
 * in a small circle.
 */
public class RenderMultiLineChargingStation extends TileEntitySpecialRenderer<TileEntityMultiLineChargingStation> {

    @Override
    public void render(TileEntityMultiLineChargingStation te, double x, double y, double z, float partialTicks,
                       int destroyStage, float alpha) {
        if (te == null || te.getWorld() == null) {
            return;
        }
        List<ItemStack> items = new ArrayList<>();
        for (int i = 0; i < te.lines.length; i++) {
            TileEntityMultiLineChargingStation.ChargeLine line = te.chargeLine(i);
            ItemStack item = ItemStack.EMPTY;
            if (line.charging) {
                item = line.input();
            } else if (line.operation != null) {
                item = line.operation.getItemInputI(0);
            }
            if (!item.isEmpty()) {
                items.add(item);
            }
        }
        if (items.isEmpty()) {
            return;
        }
        int rot = BlockMultiLineFacingMachine.facingOf(te).getHorizontalIndex();
        float radius = items.size() > 1 ? 0.15F : 0.0F;
        float scale = items.size() > 1 ? 0.7F : 1.0F;
        for (int i = 0; i < items.size(); i++) {
            double angle = 2.0D * Math.PI * i / items.size();
            GlStateManager.pushMatrix();
            GlStateManager.translate(x + 0.5D, y + 0.4D, z + 0.5D);
            GlStateManager.rotate(-90.0F * rot, 0.0F, 1.0F, 0.0F);
            GlStateManager.translate(radius * Math.sin(angle), 0.0D, radius * Math.cos(angle));
            GlStateManager.scale(scale, scale, scale);
            Minecraft.getMinecraft().getRenderItem().renderItem(items.get(i), TransformType.GROUND);
            GlStateManager.popMatrix();
        }
    }
}
