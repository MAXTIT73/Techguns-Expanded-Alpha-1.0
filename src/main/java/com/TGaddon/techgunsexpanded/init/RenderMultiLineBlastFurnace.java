package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.state.IBlockState;
import techguns.client.render.tileentities.RenderBlastfurnace;

/**
 * CLIENT ONLY. The glowing lava behind the furnace's front grate while it
 * works: Techguns' RenderBlastfurnace, drawn for a multi-line Blast Furnace
 * (its glow pane needs only the block's facing, as for the Blast Furnace).
 */
public class RenderMultiLineBlastFurnace
        extends net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer<TileEntityMultiLineBlastFurnace> {

    private final Glow glow = new Glow();

    @Override
    public void render(TileEntityMultiLineBlastFurnace te, double x, double y, double z, float partialTicks,
                       int destroyStage, float alpha) {
        if (te == null || te.getWorld() == null || !te.isWorking()) {
            return;
        }
        IBlockState state = te.getWorld().getBlockState(te.getPos());
        if (!state.getPropertyKeys().contains(BlockHorizontal.FACING)) {
            return;
        }
        this.bindTexture(net.minecraft.client.renderer.texture.TextureMap.LOCATION_BLOCKS_TEXTURE);
        this.glow.draw(state.getValue(BlockHorizontal.FACING), x, y, z);
    }

    /** RenderBlastfurnace's glow pane, by facing. */
    private static final class Glow extends RenderBlastfurnace {

        private static final float UNIT = 1.0F / 16.0F;

        void draw(net.minecraft.util.EnumFacing rot, double x, double y, double z) {
            net.minecraft.client.renderer.texture.TextureAtlasSprite tex = net.minecraft.client.Minecraft
                    .getMinecraft().getTextureMapBlocks()
                    .getAtlasSprite(net.minecraftforge.fluids.FluidRegistry.LAVA.getFlowing().toString());
            float nx = -rot.getDirectionVec().getX();
            float ny = -rot.getDirectionVec().getY();
            float nz = -rot.getDirectionVec().getZ();
            net.minecraft.client.renderer.BufferBuilder buffer =
                    net.minecraft.client.renderer.Tessellator.getInstance().getBuffer();
            buffer.begin(org.lwjgl.opengl.GL11.GL_QUADS,
                    net.minecraft.client.renderer.vertex.DefaultVertexFormats.POSITION_TEX_NORMAL);
            switch (rot) {
                case EAST:
                    this.drawGlowPane(buffer, x + UNIT * 15F + 0.0025F, y + 3 * UNIT, z + UNIT * 3, tex, 0,
                            6 * UNIT, UNIT * 10, 16, nx, ny, nz, true);
                    break;
                case WEST:
                    this.drawGlowPane(buffer, x + 0.06F, y + 3 * UNIT, z + UNIT * 3, tex, 0, 6 * UNIT,
                            UNIT * 10, 16, nx, ny, nz, false);
                    break;
                case SOUTH:
                    this.drawGlowPane(buffer, x + UNIT * 3, y + 3 * UNIT, z + 15 * UNIT + 0.0025F, tex,
                            UNIT * 10, 6 * UNIT, 0, 16, nx, ny, nz, true);
                    break;
                default:
                    this.drawGlowPane(buffer, x + UNIT * 3, y + 3 * UNIT, z + 0.06F, tex, UNIT * 10, 6 * UNIT, 0,
                            16, nx, ny, nz, false);
                    break;
            }
            net.minecraft.client.renderer.Tessellator.getInstance().draw();
        }
    }
}
