package com.TGaddon.techgunsexpanded.init;

import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraftforge.items.ItemHandlerHelper;
import techguns.TGItems;
import techguns.tileentities.GrinderTileEnt;
import techguns.tileentities.operation.GrinderRecipes;
import techguns.tileentities.operation.ItemStackHandlerPlus;
import techguns.tileentities.operation.MachineOperation;
import techguns.tileentities.operation.MachineOperationChance;

/**
 * Tiered Grinder: Techguns' Grinder (GrinderTileEnt) - the same recipes and
 * chances - with a bigger inventory and more speed.
 *  - 4 input slots (2 x 2) and 16 output slots (4 x 4) instead of 1 and 9;
 *    one operation at a time, from the first input slot that has something
 *    the Grinder can grind (and room for its results).
 *  - Each operation takes the Grinder's time divided by speed; the power per
 *    tick stays the Grinder's (as the tiered presses).
 * Slots: inputs 0-3, upgrade 4, outputs 5-20.
 */
public abstract class TileEntityTieredGrinder extends GrinderTileEnt {

    public static final int INPUTS = 4;
    public static final int SLOT_INPUT_FIRST = 0;
    public static final int SLOT_UPGRADE_TIERED = INPUTS;
    public static final int SLOT_OUTPUT_FIRST = SLOT_UPGRADE_TIERED + 1;
    public static final int OUTPUTS = 16;
    public static final int SLOT_OUTPUT_END = SLOT_OUTPUT_FIRST + OUTPUTS - 1;
    public static final int SLOTS = SLOT_OUTPUT_END + 1;

    private final float speed;

    protected TileEntityTieredGrinder(float speed) {
        super();
        this.speed = speed;
        this.inventory = new ItemStackHandlerPlus(SLOTS) {

            @Override
            protected void onContentsChanged(int slot) {
                super.onContentsChanged(slot);
                setContentsChanged(true);
            }

            @Override
            protected boolean allowItemInSlot(int slot, ItemStack stack) {
                if (slot < INPUTS) {
                    return true;
                }
                if (slot == SLOT_UPGRADE_TIERED) {
                    return TGItems.isMachineUpgrade(stack);
                }
                return false;
            }

            @Override
            protected boolean allowExtractFromSlot(int slot, int amount) {
                return slot >= SLOT_OUTPUT_FIRST && slot <= SLOT_OUTPUT_END;
            }
        };
    }

    public float getSpeed() {
        return this.speed;
    }

    /** Registry/translation name of the block (for the window title). */
    protected abstract String getBlockName();

    /** GrinderTileEnt.checkAndStartOperation, over the four input slots. */
    @Override
    protected void checkAndStartOperation() {
        this.setContentsChanged(false);
        for (int slot = SLOT_INPUT_FIRST; slot < INPUTS; slot++) {
            ItemStack in = this.inventory.getStackInSlot(slot);
            if (in.isEmpty()) {
                continue;
            }
            MachineOperation op = GrinderRecipes.getOperationForInput(in, this);
            if (op instanceof MachineOperationChance) {
                ((MachineOperationChance) op).setTile(this);
            }
            if (op == null || !this.canOutput(op)) {
                continue;
            }
            int multiplier = 1;
            for (int m = this.getMaxMachineUpgradeMultiplier(SLOT_UPGRADE_TIERED); m > 1; --m) {
                op.setStackMultiplier(m);
                if (this.canConsume(op, in) && this.canOutput(op)) {
                    multiplier = m;
                    break;
                }
            }
            op.setStackMultiplier(multiplier);

            in.shrink(op.getNeededAmountItem(0));
            this.inventory.setStackInSlot(slot, in.isEmpty() ? ItemStack.EMPTY : in);

            this.currentOperation = op;
            this.progress = 0;
            this.totaltime = Math.max(1, Math.round(op.getTime() / this.speed));
            if (!this.world.isRemote) {
                this.needUpdate();
            }
            return;
        }
    }

    private boolean canConsume(MachineOperation op, ItemStack in) {
        return in.getCount() >= op.getInputs().get(0).getCount() * op.getStackMultiplier();
    }

    @Override
    protected boolean canOutput(MachineOperation op) {
        return this.inventory.canInsertAll(SLOT_OUTPUT_FIRST, SLOT_OUTPUT_END, op.getOutputsWithMult());
    }

    @Override
    protected void finishedOperation() {
        List<ItemStack> leftover = this.inventory.mergeAll(SLOT_OUTPUT_FIRST, SLOT_OUTPUT_END,
                this.currentOperation.getOutputsWithMult());
        if (!this.world.isRemote) {
            for (ItemStack s : leftover) {
                if (!s.isEmpty()) {
                    this.world.spawnEntity(new EntityItem(this.world, this.pos.getX() + 0.5D,
                            this.pos.getY() + 0.5D, this.pos.getZ() + 0.5D, s));
                }
            }
        }
    }

    /** Shift-click target: the upgrade slot, or an input slot (one with the same item that has room, else an empty one). */
    @Override
    public int getValidSlotForItemInMachine(ItemStack item) {
        if (TGItems.isMachineUpgrade(item)) {
            return SLOT_UPGRADE_TIERED;
        }
        if (!GrinderRecipes.hasRecipeForInput(item)) {
            return -1;
        }
        for (int slot = SLOT_INPUT_FIRST; slot < INPUTS; slot++) {
            ItemStack in = this.inventory.getStackInSlot(slot);
            if (!in.isEmpty() && in.getCount() < in.getMaxStackSize()
                    && ItemHandlerHelper.canItemStacksStack(in, item)) {
                return slot;
            }
        }
        for (int slot = SLOT_INPUT_FIRST; slot < INPUTS; slot++) {
            if (this.inventory.getStackInSlot(slot).isEmpty()) {
                return slot;
            }
        }
        return -1;
    }

    /**
     * Older saves (made with the Grinder's 11 slots: input, upgrade, 9
     * outputs) are moved into the bigger inventory.
     */
    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        if (this.inventory.getSlots() != SLOTS) {
            int old = this.inventory.getSlots();
            ItemStack[] stacks = new ItemStack[old];
            for (int i = 0; i < old; i++) {
                stacks[i] = this.inventory.getStackInSlot(i);
            }
            this.inventory.setSize(SLOTS);
            if (old > 0) {
                this.inventory.setStackInSlot(SLOT_INPUT_FIRST, stacks[0]);
            }
            if (old > 1) {
                this.inventory.setStackInSlot(SLOT_UPGRADE_TIERED, stacks[1]);
            }
            for (int i = 2; i < old && SLOT_OUTPUT_FIRST + i - 2 <= SLOT_OUTPUT_END; i++) {
                this.inventory.setStackInSlot(SLOT_OUTPUT_FIRST + i - 2, stacks[i]);
            }
        }
    }

    @Override
    public ITextComponent getDisplayName() {
        return new TextComponentTranslation("tile." + this.getBlockName() + ".name");
    }

    /**
     * Keep the tile entity while the block stays (turning it changes only its
     * facing). The Grinder's own check reads Techguns' machine-type property,
     * which our blocks do not have.
     */
    @Override
    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }
}
