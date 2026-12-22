package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Block of a multi-line machine drawn as a block model (like Techguns'
 * SimpleMachine: Charging Station, Blast Furnace) rather than by a tile
 * entity renderer: the model comes from the blockstate (the tier's own
 * texture) and is turned by a facing property; the block faces the player
 * who places it. A tile entity renderer may still add things (the items
 * being charged, the furnace's glow).
 */
public class BlockMultiLineFacingMachine extends BlockMultiLineMachine {

    /** As SimpleMachine.FACING. */
    public static final PropertyDirection FACING = BlockHorizontal.FACING;

    public BlockMultiLineFacingMachine(String name,
                                       java.util.function.Supplier<? extends techguns.tileentities.BasicOwnedTileEnt> tile,
                                       int guiId) {
        super(name, tile, guiId);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, FACING);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return this.getDefaultState().withProperty(FACING, EnumFacing.getHorizontal(meta & 3));
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(FACING).getHorizontalIndex();
    }

    /** SimpleMachine: facing the player who places it. */
    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY,
                                            float hitZ, int meta, EntityLivingBase placer) {
        return this.getDefaultState().withProperty(FACING, placer.getHorizontalFacing().getOpposite());
    }

    @Override
    public IBlockState withRotation(IBlockState state, Rotation rot) {
        return state.withProperty(FACING, rot.rotate(state.getValue(FACING)));
    }

    @Override
    public IBlockState withMirror(IBlockState state, Mirror mirror) {
        return state.withRotation(mirror.toRotation(state.getValue(FACING)));
    }

    /** The block model (OBJ), not the tile entity renderer. */
    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    /** Which way a machine of this kind faces (north if the block is gone). */
    public static EnumFacing facingOf(net.minecraft.tileentity.TileEntity tile) {
        IBlockState state = tile.getWorld().getBlockState(tile.getPos());
        if (state.getPropertyKeys().contains(FACING)) {
            return state.getValue(FACING);
        }
        return EnumFacing.NORTH;
    }
}
