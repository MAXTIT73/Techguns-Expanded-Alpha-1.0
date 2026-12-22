package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;
import techguns.gui.widgets.SlotAmmoPressInput;
import techguns.gui.widgets.SlotFabricator;
import techguns.gui.widgets.SlotItemHandlerOutput;
import techguns.gui.widgets.SlotMachineUpgrade;
import techguns.gui.widgets.SlotTG;
import techguns.tileentities.operation.ItemStackHandlerPlus;

/**
 * Multi-line Ammo Press window slots: the Ammo Press's metal, metal, powder
 * inputs (with its empty-slot pictures) and output once per line
 * (AmmoPressLayout), its upgrade slot, and each line's build plan synced to
 * the client.
 */
public class ContainerMultiLineAmmoPress extends ContainerMultiLineMachine {

    public ContainerMultiLineAmmoPress(InventoryPlayer player, TileEntityMultiLineAmmoPress press,
                                       AmmoPressLayout layout) {
        super(player, press, layout);
    }

    @Override
    protected void addMachineSlots(ItemStackHandlerPlus handler, MachineLayout layout) {
        for (TileEntityMultiLineMachine.Line line : this.machine.lines) {
            int x = layout.lineX[line.index];
            int y = layout.lineY[line.index];
            this.addSlotToContainer(new LineInputSlot(handler, line.firstSlot, 0, x, y,
                    SlotTG.INGOTDARKSLOT_TEX));
            this.addSlotToContainer(new LineInputSlot(handler, line.firstSlot + 1, 1,
                    x + AmmoPressLayout.INPUT_SPACING, y, SlotTG.INGOTSLOT_TEX));
            this.addSlotToContainer(new LineInputSlot(handler, line.firstSlot + 2, 2,
                    x + 2 * AmmoPressLayout.INPUT_SPACING, y, SlotFabricator.FABRICATOR_SLOTTEX_POWDER));
            this.addSlotToContainer(new SlotItemHandlerOutput(handler, line.slotOut,
                    x + AmmoPressLayout.OUTPUT_OFFSET_X, y + AmmoPressLayout.OUTPUT_DY));
            if (line.index == 0) {
                this.addSlotToContainer(new SlotMachineUpgrade(handler, this.machine.upgradeSlot,
                        layout.upgradeX, layout.upgradeY));
            }
        }
    }

    /** One build plan per line. */
    @Override
    protected int getExtraFieldCount() {
        return this.machine.lines.length;
    }

    @Override
    protected int getExtraField(int i) {
        return ((TileEntityMultiLineAmmoPress) this.machine).ammoLine(i).buildPlan;
    }

    @Override
    protected void setExtraField(int i, int value) {
        ((TileEntityMultiLineAmmoPress) this.machine).ammoLine(i).buildPlan = (byte) value;
    }

    /**
     * An Ammo Press input slot of any line. Techguns' SlotAmmoPressInput
     * decides what fits from the slot's index in the inventory (0 metal 1,
     * 1 metal 2, 2 powder) - right only for line 1, so the other lines took
     * nothing. This one asks with the slot's place in its line instead.
     */
    static class LineInputSlot extends SlotAmmoPressInput {

        private final int kind;

        LineInputSlot(ItemStackHandlerPlus handler, int slot, int kind, int x, int y,
                      net.minecraft.util.ResourceLocation background) {
            super(handler, slot, x, y, background);
            this.kind = kind;
        }

        @Override
        public boolean isItemValid(net.minecraft.item.ItemStack stack) {
            return techguns.tileentities.operation.AmmoPressBuildPlans.isValidFor(stack, this.kind);
        }
    }
}
