package com.TGaddon.techgunsexpanded.init;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.items.CapabilityItemHandler;

/**
 * A tiered Fabricator's housing (as Techguns' FabricatorTileEntSlave of type
 * housing): while part of a formed Fabricator it remembers the controller and
 * passes items and energy (pipes, cables) on to it.
 */
public class TileEntityFabricatorHousing extends TileEntity {

    private BlockPos masterPos;

    public BlockPos getMasterPos() {
        return this.masterPos;
    }

    public void link(BlockPos master) {
        this.masterPos = master.toImmutable();
        this.markDirty();
    }

    public void unlink() {
        this.masterPos = null;
        this.markDirty();
    }

    public TileEntityMultiLineFabricator getMaster() {
        if (this.masterPos == null || this.world == null) {
            return null;
        }
        TileEntity tile = this.world.getTileEntity(this.masterPos);
        if (tile instanceof TileEntityMultiLineFabricator && ((TileEntityMultiLineFabricator) tile).isFormed()) {
            return (TileEntityMultiLineFabricator) tile;
        }
        return null;
    }

    private static boolean passedOn(Capability<?> capability) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capability == CapabilityEnergy.ENERGY;
    }

    @Override
    public boolean hasCapability(Capability<?> capability, EnumFacing facing) {
        if (passedOn(capability)) {
            TileEntityMultiLineFabricator master = this.getMaster();
            if (master != null) {
                return master.hasCapability(capability, facing);
            }
        }
        return super.hasCapability(capability, facing);
    }

    @Override
    public <T> T getCapability(Capability<T> capability, EnumFacing facing) {
        if (passedOn(capability)) {
            TileEntityMultiLineFabricator master = this.getMaster();
            if (master != null) {
                return master.getCapability(capability, facing);
            }
        }
        return super.getCapability(capability, facing);
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        if (this.masterPos != null) {
            compound.setInteger("masterX", this.masterPos.getX());
            compound.setInteger("masterY", this.masterPos.getY());
            compound.setInteger("masterZ", this.masterPos.getZ());
        }
        return super.writeToNBT(compound);
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        if (compound.hasKey("masterX")) {
            this.masterPos = new BlockPos(compound.getInteger("masterX"), compound.getInteger("masterY"),
                    compound.getInteger("masterZ"));
        } else {
            this.masterPos = null;
        }
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        return this.writeToNBT(new NBTTagCompound());
    }

    @Override
    public SPacketUpdateTileEntity getUpdatePacket() {
        return new SPacketUpdateTileEntity(this.pos, 1, this.getUpdateTag());
    }

    @Override
    public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity packet) {
        this.readFromNBT(packet.getNbtCompound());
    }

    /**
     * Keep the tile entity while the block stays: forming and unforming
     * change only the block's "formed" property (Forge would otherwise make a
     * new, empty tile entity).
     */
    @Override
    public boolean shouldRefresh(net.minecraft.world.World world, BlockPos pos, net.minecraft.block.state.IBlockState oldState,
                                 net.minecraft.block.state.IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }
}
