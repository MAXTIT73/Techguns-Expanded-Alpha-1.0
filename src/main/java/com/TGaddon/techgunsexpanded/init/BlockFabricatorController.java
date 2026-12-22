package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import techguns.util.TextUtil;

/**
 * Controller of a tiered Fabricator (Techguns' Fabricator Controller, one per
 * tier). As Techguns': right-clicking it on a side while it is not formed
 * tries to form the Fabricator facing that side (FabricatorStructure);
 * otherwise - or sneaking - it opens the window. Formed it is invisible:
 * its renderer draws the whole machine.
 */
public class BlockFabricatorController extends BlockMultiLineMachine {

    public static final PropertyBool FORMED = PropertyBool.create("formed");

    private final java.util.function.Supplier<BlockFabricatorHousing> housing;

    public BlockFabricatorController(String name,
                                     java.util.function.Supplier<? extends TileEntityMultiLineFabricator> tile,
                                     int guiId, java.util.function.Supplier<BlockFabricatorHousing> housing) {
        super(name, tile, guiId);
        this.housing = housing;
        this.setDefaultState(this.blockState.getBaseState().withProperty(FORMED, false));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, FORMED);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return this.getDefaultState().withProperty(FORMED, (meta & 1) == 1);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(FORMED) ? 1 : 0;
    }

    @Override
    public int damageDropped(IBlockState state) {
        return 0;
    }

    /** Its block model (a cube unformed, nothing formed); the renderer adds the formed machine. */
    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public BlockRenderLayer getBlockLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return state.getValue(FORMED) ? BlockFaceShape.UNDEFINED : BlockFaceShape.SOLID;
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player,
                                    EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (world.isRemote) {
            return true;
        }
        TileEntity te = world.getTileEntity(pos);
        if (!(te instanceof TileEntityMultiLineFabricator)) {
            return true;
        }
        TileEntityMultiLineFabricator master = (TileEntityMultiLineFabricator) te;
        if (!master.isUseableByPlayer(player)) {
            player.sendStatusMessage(new TextComponentString(
                    TextUtil.trans("techguns.container.security.denied")), true);
            return true;
        }
        if (!master.isFormed() && !player.isSneaking()
                && FabricatorStructure.INSTANCE.canFormFromSide(facing)) {
            if (FabricatorStructure.INSTANCE.check(world, player, pos, facing, this.housing.get())) {
                master.formStructure(facing);
            }
            return true;
        }
        return super.onBlockActivated(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
}
