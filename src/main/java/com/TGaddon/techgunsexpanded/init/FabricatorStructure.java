package com.TGaddon.techgunsexpanded.init;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import techguns.TGBlocks;
import techguns.blocks.machines.EnumMultiBlockMachineType;
import techguns.blocks.machines.MultiBlockMachine;
import techguns.blocks.machines.multiblocks.MultiBlockMachineSchematic;
import techguns.packets.PacketMultiBlockFormInvalidBlockMessage;
import techguns.tileentities.FabricatorTileEntMaster;
import techguns.tileentities.MultiBlockMachineTileEntMaster;

/**
 * The shape of a tiered Fabricator: Techguns' FabricatorDefinition with the
 * tier's own housing. 2 x 2 x 2, seen from the clicked side of the
 * controller ("front"):
 *  - bottom: the controller (front right), the tier's housing behind it and
 *    two more to its left;
 *  - top: four of Techguns' Fabricator Glass.
 * Wrong blocks get Techguns' red ping and its error message.
 */
public final class FabricatorStructure extends MultiBlockMachineSchematic {

    public static final FabricatorStructure INSTANCE = new FabricatorStructure();

    private FabricatorStructure() {
        super(FabricatorTileEntMaster.class);
    }

    /** The three housing places. */
    public static List<BlockPos> housings(BlockPos master, EnumFacing front) {
        BlockPos behind = master.offset(front.getOpposite());
        EnumFacing left = front.rotateY();
        List<BlockPos> list = new ArrayList<>();
        list.add(behind);
        list.add(master.offset(left));
        list.add(behind.offset(left));
        return list;
    }

    /** The four glass places. */
    public static List<BlockPos> glass(BlockPos master, EnumFacing front) {
        List<BlockPos> list = new ArrayList<>();
        list.add(master.up());
        for (BlockPos p : housings(master, front)) {
            list.add(p.up());
        }
        return list;
    }

    /** Techguns' Fabricator Glass, as placed (formed or not). */
    public static IBlockState glassState(boolean formed) {
        return TGBlocks.MULTIBLOCK_MACHINE.getDefaultState()
                .withProperty(TGBlocks.MULTIBLOCK_MACHINE.MACHINE_TYPE, EnumMultiBlockMachineType.FABRICATOR_GLASS)
                .withProperty(MultiBlockMachine.FORMED, formed);
    }

    /** Whether the blocks for the controller at master, facing front, are there (unformed), with pings if not. */
    public boolean check(World w, EntityPlayer player, BlockPos master, EnumFacing front,
                         BlockFabricatorHousing housing) {
        boolean ok = true;
        for (BlockPos p : housings(master, front)) {
            IBlockState s = w.getBlockState(p);
            if (s.getBlock() != housing || s.getValue(BlockFabricatorHousing.FORMED)) {
                sendErrorPing(w, p, player, 0, false);
                ok = false;
            }
        }
        IBlockState glass = glassState(false);
        for (BlockPos p : glass(master, front)) {
            if (w.getBlockState(p) != glass) {
                sendErrorPing(w, p, player, 0, false);
                ok = false;
            }
        }
        if (!ok) {
            sendErrorMSG(w, master, player, PacketMultiBlockFormInvalidBlockMessage.MSG_TYPE_MULTIBLOCK_ERROR);
        }
        return ok;
    }

    /** Whether the formed structure is still whole (housings of this tier linked to master, glass in place). */
    public static boolean isIntact(World w, BlockPos master, EnumFacing front, BlockFabricatorHousing housing) {
        for (BlockPos p : housings(master, front)) {
            if (w.getBlockState(p).getBlock() != housing) {
                return false;
            }
        }
        for (BlockPos p : glass(master, front)) {
            IBlockState s = w.getBlockState(p);
            if (s.getBlock() != TGBlocks.MULTIBLOCK_MACHINE
                    || s.getValue(TGBlocks.MULTIBLOCK_MACHINE.MACHINE_TYPE) != EnumMultiBlockMachineType.FABRICATOR_GLASS) {
                return false;
            }
        }
        return true;
    }

    // Techguns' schematic interface: tiered Fabricators form through their own
    // controller block (BlockFabricatorController), not Techguns' register.

    @Override
    public boolean checkForm(World w, EntityPlayer player, BlockPos masterPos, EnumFacing direction) {
        return false;
    }

    @Override
    public boolean form(World w, EntityPlayer player, BlockPos masterPos, EnumFacing direction) {
        return false;
    }

    @Override
    public void unform(World w, MultiBlockMachineTileEntMaster master) {
    }

    @Override
    public boolean canFormFromSide(EnumFacing side) {
        return side != null && side.getAxis().isHorizontal();
    }
}
