package com.TGaddon.techgunsexpanded.init;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import techguns.TGSounds;
import techguns.tileentities.FabricatorTileEntMaster;
import techguns.tileentities.operation.FabricatorRecipe;
import techguns.tileentities.operation.FabricatorRecipe.RecipeData;
import techguns.tileentities.operation.MachineOperation;

/**
 * Multi-line Fabricator: the controller of a tiered Fabricator - Techguns'
 * Fabricator (FabricatorTileEntMaster) with several independent lines
 * (TileEntityMultiLineMachine), each faster (speed).
 *
 * Like Techguns' Fabricator it works only while its multiblock is formed
 * (FabricatorStructure: the controller, three of the tier's housings, four
 * Fabricator Glass); right-clicking the unformed controller on a side forms
 * it facing that side. Breaking any part unforms it.
 *
 * Each line: input, wires, powder, plate, output (line 1 and the upgrade slot
 * where the Fabricator has them); Techguns' Fabricator recipes
 * (FabricatorRecipe), the Fabricator's time (100 ticks) divided by speed and
 * its power per tick (80, times the stack upgrade's multiplier).
 */
public abstract class TileEntityMultiLineFabricator extends TileEntityMultiLineMachine {

    public static final int BASE_TIME = 100;
    /** The Fabricator's energy buffer, per line. */
    public static final int POWER_PER_LINE = 100000;
    private static final int CHECK_INTERVAL = 20;

    protected boolean formed;
    protected EnumFacing multiblockDirection = EnumFacing.NORTH;

    protected TileEntityMultiLineFabricator(int lineCount, float speed) {
        super(lineCount, 5, speed, BASE_TIME, FabricatorTileEntMaster.powerPerTick, POWER_PER_LINE * lineCount);
    }

    /** The tier's housing block (FabricatorStructure). */
    public abstract BlockFabricatorHousing getHousingBlock();

    @Override
    protected Line createLine(int index, int firstSlot) {
        return new FabricatorLine(index, firstSlot);
    }

    public boolean isFormed() {
        return this.formed;
    }

    public EnumFacing getMultiblockDirection() {
        return this.multiblockDirection;
    }

    /** As Techguns' multiblock masters: works only formed. */
    @Override
    protected boolean enabled() {
        return this.formed;
    }

    @Override
    public void update() {
        super.update();
        // Glass is Techguns' block, so its breaking is not reported here: look now and then.
        if (!this.world.isRemote && this.formed && this.world.getTotalWorldTime() % CHECK_INTERVAL == 0
                && !FabricatorStructure.isIntact(this.world, this.pos, this.multiblockDirection,
                this.getHousingBlock())) {
            this.unformStructure();
        }
    }

    // ------------------------------------------------------------------
    // Forming
    // ------------------------------------------------------------------

    /** Forms the structure facing front (already checked): controller, housings and glass turn "formed". */
    public void formStructure(EnumFacing front) {
        this.formed = true;
        this.multiblockDirection = front;
        setFormed(this.pos, true);
        for (BlockPos p : FabricatorStructure.housings(this.pos, front)) {
            TileEntity tile = this.world.getTileEntity(p);
            if (tile instanceof TileEntityFabricatorHousing) {
                ((TileEntityFabricatorHousing) tile).link(this.pos);
            }
            setFormed(p, true);
        }
        IBlockState glass = FabricatorStructure.glassState(true);
        for (BlockPos p : FabricatorStructure.glass(this.pos, front)) {
            this.world.setBlockState(p, glass, 3);
        }
        this.setContentsChanged(true);
        this.needUpdate();
    }

    /** Unforms what is left of the structure: the blocks become visible again, the machine stops. */
    public void unformStructure() {
        if (!this.formed) {
            return;
        }
        this.formed = false;
        setFormed(this.pos, false);
        for (BlockPos p : FabricatorStructure.housings(this.pos, this.multiblockDirection)) {
            TileEntity tile = this.world.getTileEntity(p);
            if (tile instanceof TileEntityFabricatorHousing
                    && this.pos.equals(((TileEntityFabricatorHousing) tile).getMasterPos())) {
                ((TileEntityFabricatorHousing) tile).unlink();
                setFormed(p, false);
            }
        }
        IBlockState formedGlass = FabricatorStructure.glassState(true);
        for (BlockPos p : FabricatorStructure.glass(this.pos, this.multiblockDirection)) {
            if (this.world.getBlockState(p) == formedGlass) {
                this.world.setBlockState(p, FabricatorStructure.glassState(false), 3);
            }
        }
        this.needUpdate();
    }

    /** Sets the "formed" property of one of our blocks (controller or housing) at p, if it is one. */
    private void setFormed(BlockPos p, boolean value) {
        IBlockState s = this.world.getBlockState(p);
        if (s.getBlock() instanceof BlockFabricatorController) {
            this.world.setBlockState(p, s.withProperty(BlockFabricatorController.FORMED, value), 3);
        } else if (s.getBlock() instanceof BlockFabricatorHousing) {
            this.world.setBlockState(p, s.withProperty(BlockFabricatorHousing.FORMED, value), 3);
        }
    }

    @Override
    public void onBlockBreak() {
        super.onBlockBreak();
        if (!this.world.isRemote) {
            this.unformStructure();
        }
    }

    /** The whole formed machine (the renderer draws it from the controller). */
    @Override
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.formed) {
            EnumFacing left = this.multiblockDirection.rotateY();
            BlockPos other = this.pos.offset(this.multiblockDirection, 2).offset(left, 2).up(2);
            BlockPos first = this.pos.offset(this.multiblockDirection.getOpposite(), 2).offset(left.getOpposite(), 1)
                    .down();
            return new AxisAlignedBB(first, other);
        }
        return super.getRenderBoundingBox();
    }

    @Override
    public void writeClientDataToNBT(NBTTagCompound tags) {
        super.writeClientDataToNBT(tags);
        tags.setBoolean("formed", this.formed);
        tags.setByte("multiblockDirection", (byte) this.multiblockDirection.getIndex());
    }

    @Override
    public void readClientDataFromNBT(NBTTagCompound tags) {
        super.readClientDataFromNBT(tags);
        this.formed = tags.getBoolean("formed");
        EnumFacing dir = EnumFacing.getFront(tags.getByte("multiblockDirection"));
        this.multiblockDirection = dir.getAxis().isHorizontal() ? dir : EnumFacing.NORTH;
    }

    /** The item a line shows on the fabricator's table (RenderFabricator: plate or input, then the result). */
    public ItemStack displayItem() {
        for (Line line : this.lines) {
            if (line.operation != null) {
                if (line.getProgress() < 0.8F) {
                    ItemStack plate = line.operation.getItemInputI(3);
                    return plate.isEmpty() ? line.operation.getItemInputI(0) : plate;
                }
                return line.operation.getItemOutput0();
            }
        }
        return ItemStack.EMPTY;
    }

    public float displayProgress() {
        for (Line line : this.lines) {
            if (line.operation != null) {
                return line.getProgress();
            }
        }
        return 0.0F;
    }

    /** One line: the Fabricator's work on its own four inputs and output. */
    public class FabricatorLine extends Line {

        FabricatorLine(int index, int firstSlot) {
            super(index, firstSlot);
        }

        /** Which of this line's slots an item may go in: FabricatorSlotRules (as Techguns' Fabricator). */
        @Override
        protected boolean isItemValid(int slot, ItemStack item) {
            return FabricatorSlotRules.isValid(slot - this.firstSlot, item);
        }

        /** Shift-click prefers the slot where the item fits a recipe with what is already in the line. */
        @Override
        protected boolean fitsRecipe(int slot, ItemStack item) {
            ItemStack[] current = new ItemStack[4];
            for (int k = 0; k < 4; k++) {
                current[k] = this.stackIn(this.firstSlot + k);
            }
            return FabricatorSlotRules.fitsRecipe(slot - this.firstSlot, item, current);
        }

        /** FabricatorTileEntMaster.checkAndStartOperation for this line's slots. */
        @Override
        protected void checkAndStart() {
            int s = this.firstSlot;
            RecipeData data = FabricatorRecipe.getRecipeDataFor(this.stackIn(s), this.stackIn(s + 1),
                    this.stackIn(s + 2), this.stackIn(s + 3), this.maxStack(), this.stackIn(this.slotOut));
            if (data == null) {
                return;
            }
            // RecipeData.createOperation, for this line's slots.
            ItemStack input = taken(s, data.inputConsumption);
            ItemStack wires = taken(s + 1, data.wireConsumption);
            ItemStack powder = taken(s + 2, data.powderConsumption);
            ItemStack plates = taken(s + 3, data.plateConsumption);
            ItemStack out = data.output.copy();
            out.setCount(data.outputAmount);
            MachineOperation operation = new MachineOperation(out, input, wires, powder, plates);
            operation.setStackMultiplier(data.stackMultiplier);
            operation.setPowerPerTick(FabricatorTileEntMaster.powerPerTick);

            consume(s, data.inputConsumption * data.stackMultiplier);
            consume(s + 1, data.wireConsumption * data.stackMultiplier);
            consume(s + 2, data.powderConsumption * data.stackMultiplier);
            consume(s + 3, data.plateConsumption * data.stackMultiplier);
            this.start(operation);
        }

        /** A copy of what is in slot, amount of it (empty if the slot is empty). */
        private ItemStack taken(int slot, int amount) {
            ItemStack stack = this.stackIn(slot).copy();
            if (!stack.isEmpty()) {
                stack.setCount(amount);
            }
            return stack;
        }

        private void consume(int slot, int amount) {
            if (amount <= 0) {
                return;
            }
            ItemStack stack = this.stackIn(slot);
            stack.shrink(amount);
            inventory.setStackInSlot(slot, stack.isEmpty() ? ItemStack.EMPTY : stack);
        }

        /** FabricatorTileEntMaster.playAmbientSound. */
        @Override
        protected void playSound() {
            if (world.isRemote && this.progress == 1) {
                world.playSound(pos.getX(), pos.getY(), pos.getZ(), TGSounds.FABRICATOR_WORK, SoundCategory.BLOCKS,
                        0.5F, 1.0F, true);
            }
        }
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
