package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import techguns.gui.containers.BasicMachineContainer;
import techguns.gui.widgets.SlotItemHandlerOutput;
import techguns.gui.widgets.SlotMachineInput;
import techguns.gui.widgets.SlotMachineUpgrade;
import techguns.tileentities.operation.ItemStackHandlerPlus;

/**
 * Tiered Grinder window slots (GuiTieredGrinder): 2 x 2 inputs, the upgrade
 * slot, 4 x 4 outputs - in the tile's slot order - then the player's
 * inventory, moved for the wider, taller window.
 */
public class ContainerTieredGrinder extends BasicMachineContainer {

    /** Window size: wider than the Grinder's, and one slot row taller (4 x 4 outputs do not fit otherwise). */
    public static final int WIDTH = 190;
    public static final int HEIGHT = 184;
    public static final int INVENTORY_OFFSET_X = (WIDTH - 176) / 2;
    public static final int INVENTORY_OFFSET_Y = HEIGHT - 166;

    public static final int INPUT_X = 20;
    public static final int INPUT_Y = 35;
    public static final int UPGRADE_X = 71;
    public static final int UPGRADE_Y = 17;
    public static final int OUTPUT_X = 108;
    public static final int OUTPUT_Y = 17;
    /** The Grinder's arrows (43 x 23), between the inputs and the outputs. */
    public static final int ARROW_X = 59;
    public static final int ARROW_Y = 42;

    private final TileEntityTieredGrinder grinder;

    public ContainerTieredGrinder(InventoryPlayer player, TileEntityTieredGrinder grinder) {
        super(player, grinder);
        this.grinder = grinder;
        ItemStackHandlerPlus handler = grinder.getInventory();
        for (int i = 0; i < TileEntityTieredGrinder.INPUTS; i++) {
            this.addSlotToContainer(new SlotMachineInput(handler, TileEntityTieredGrinder.SLOT_INPUT_FIRST + i,
                    INPUT_X + (i % 2) * 18, INPUT_Y + (i / 2) * 18));
        }
        this.addSlotToContainer(new SlotMachineUpgrade(handler, TileEntityTieredGrinder.SLOT_UPGRADE_TIERED,
                UPGRADE_X, UPGRADE_Y));
        for (int i = 0; i < TileEntityTieredGrinder.OUTPUTS; i++) {
            this.addSlotToContainer(new SlotItemHandlerOutput(handler, TileEntityTieredGrinder.SLOT_OUTPUT_FIRST + i,
                    OUTPUT_X + (i % 4) * 18, OUTPUT_Y + (i / 4) * 18));
        }
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlotToContainer(new Slot(player, col + row * 9 + 9,
                        8 + INVENTORY_OFFSET_X + col * 18, 84 + INVENTORY_OFFSET_Y + row * 18));
            }
        }
        for (int col = 0; col < 9; ++col) {
            this.addSlotToContainer(new Slot(player, col, 8 + INVENTORY_OFFSET_X + col * 18,
                    142 + INVENTORY_OFFSET_Y));
        }
    }

    /** Machine slots out to the player; player's items into the slot the grinder picks. */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer ply, int id) {
        int machineSlots = TileEntityTieredGrinder.SLOTS;
        int all = machineSlots + 36;
        Slot slot = this.inventorySlots.get(id);
        if (slot == null || !slot.getHasStack()) {
            return ItemStack.EMPTY;
        }
        ItemStack stack1 = slot.getStack();
        ItemStack stack = stack1.copy();
        if (id < machineSlots) {
            if (!this.mergeItemStack(stack1, machineSlots, all, true)) {
                return ItemStack.EMPTY;
            }
            slot.onSlotChange(stack1, stack);
        } else {
            int target = this.grinder.getValidSlotForItemInMachine(stack1);
            if (target < 0 || !this.mergeItemStack(stack1, target, target + 1, false)) {
                return ItemStack.EMPTY;
            }
        }
        if (stack1.isEmpty()) {
            slot.putStack(ItemStack.EMPTY);
        } else {
            slot.onSlotChanged();
        }
        if (stack1.getCount() == stack.getCount()) {
            return ItemStack.EMPTY;
        }
        slot.onTake(ply, stack1);
        return stack;
    }
}
