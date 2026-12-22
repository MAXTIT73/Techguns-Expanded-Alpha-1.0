package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;
import techguns.gui.widgets.SlotFabricator;
import techguns.gui.widgets.SlotItemHandlerOutput;
import techguns.gui.widgets.SlotMachineInput;
import techguns.gui.widgets.SlotMachineUpgrade;
import techguns.tileentities.operation.FabricatorRecipe;
import techguns.tileentities.operation.ItemStackHandlerPlus;

/**
 * Multi-line Fabricator window slots: the Fabricator's input, wires, powder
 * and plate slots (with their pictures) and output once per line
 * (FabricatorLayout), the upgrade slot.
 */
public class ContainerMultiLineFabricator extends ContainerMultiLineMachine {

    public ContainerMultiLineFabricator(InventoryPlayer player, TileEntityMultiLineFabricator fabricator,
                                        FabricatorLayout layout) {
        super(player, fabricator, layout);
    }

    @Override
    protected void addMachineSlots(ItemStackHandlerPlus handler, MachineLayout layout) {
        for (TileEntityMultiLineMachine.Line line : this.machine.lines) {
            int x = layout.lineX[line.index];
            int y = layout.lineY[line.index];
            int s = line.firstSlot;
            this.addSlotToContainer(new SlotMachineInput(handler, s, x, y));
            this.addSlotToContainer(new SlotFabricator(handler, s + 1, x + FabricatorLayout.WIRES_DX, y,
                    FabricatorRecipe.items_wireslot, SlotFabricator.FABRICATOR_SLOTTEX_WIRES));
            this.addSlotToContainer(new SlotFabricator(handler, s + 2, x + FabricatorLayout.POWDER_DX, y,
                    FabricatorRecipe.items_powderslot, SlotFabricator.FABRICATOR_SLOTTEX_POWDER));
            this.addSlotToContainer(new SlotFabricator(handler, s + 3, x + FabricatorLayout.PLATE_DX, y,
                    FabricatorRecipe.items_plateslot, SlotFabricator.FABRICATOR_SLOTTEX_PLATE));
            this.addSlotToContainer(new SlotItemHandlerOutput(handler, line.slotOut,
                    x + FabricatorLayout.OUTPUT_DX, y));
            if (line.index == 0) {
                this.addSlotToContainer(new SlotMachineUpgrade(handler, this.machine.upgradeSlot,
                        layout.upgradeX, layout.upgradeY));
            }
        }
    }
}
