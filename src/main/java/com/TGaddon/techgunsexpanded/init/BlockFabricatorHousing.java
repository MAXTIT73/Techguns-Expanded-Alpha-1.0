package com.TGaddon.techgunsexpanded.init;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import techguns.Techguns;

/**
 * Housing of a tiered Fabricator (Techguns' Fabricator Housing, one per
 * tier). A plain block until the Fabricator is formed; then invisible (the
 * controller's renderer draws the whole machine) and passing items and energy
 * on to the controller (TileEntityFabricatorHousing). Breaking it unforms
 * the Fabricator.
 */
public class BlockFabricatorHousing extends Block implements ITileEntityProvider {

    public static final PropertyBool FORMED = PropertyBool.create("formed");

    public BlockFabricatorHousing(String name) {
        super(Material.IRON);
        setUnlocalizedName(name);
        setRegistryName(TechgunsExpanded.MODID, name);
        setHardness(5.0f);
        setResistance(10.0f);
        setSoundType(SoundType.METAL);
        setCreativeTab(Techguns.tabTechgun);
        setDefaultState(this.blockState.getBaseState().withProperty(FORMED, false));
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

    /** Placed unformed (the item has no state). */
    @Override
    public int damageDropped(IBlockState state) {
        return 0;
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TileEntityFabricatorHousing();
    }

    /** Formed: drawn by the controller, so neighbours must not hide their faces. */
    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public BlockRenderLayer getBlockLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return state.getValue(FORMED) ? BlockFaceShape.UNDEFINED : BlockFaceShape.SOLID;
    }

    /** Formed: right-clicking the housing works as on the controller (opens the window). */
    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, net.minecraft.entity.player.EntityPlayer player,
                                    net.minecraft.util.EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!state.getValue(FORMED)) {
            return false;
        }
        if (!world.isRemote) {
            TileEntity tile = world.getTileEntity(pos);
            if (tile instanceof TileEntityFabricatorHousing) {
                TileEntityMultiLineFabricator master = ((TileEntityFabricatorHousing) tile).getMaster();
                if (master != null) {
                    IBlockState masterState = world.getBlockState(master.getPos());
                    masterState.getBlock().onBlockActivated(world, master.getPos(), masterState, player, hand,
                            facing, hitX, hitY, hitZ);
                }
            }
        }
        return true;
    }

    /** Breaking a housing unforms its Fabricator. */
    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        if (!world.isRemote) {
            TileEntity tile = world.getTileEntity(pos);
            if (tile instanceof TileEntityFabricatorHousing) {
                TileEntityMultiLineFabricator master = ((TileEntityFabricatorHousing) tile).getMaster();
                if (master != null) {
                    master.unformStructure();
                }
            }
        }
        super.breakBlock(world, pos, state);
    }
}
