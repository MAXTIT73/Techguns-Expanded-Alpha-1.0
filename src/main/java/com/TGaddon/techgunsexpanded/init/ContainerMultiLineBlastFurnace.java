package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;
import techguns.gui.widgets.SlotFabricator;
import techguns.gui.widgets.SlotItemHandlerOutput;
import techguns.gui.widgets.SlotMachineInputBG;
import techguns.gui.widgets.SlotMachineUpgrade;
import techguns.gui.widgets.SlotTG;
import techguns.tileentities.operation.ItemStackHandlerPlus;

/**
 * Multi-line Blast Furnace window slots: the Blast Furnace's two inputs (with
 * its ingot and powder pictures) and output once per line (BlastFurnaceLayout),
 * the upgrade slot.
 */
public class ContainerMultiLineBlastFurnace extends ContainerMultiLineMachine {

    public ContainerMultiLineBlastFurnace(InventoryPlayer player, TileEntityMultiLineBlastFurnace furnace,
                                          BlastFurnaceLayout layout) {
        super(player, furnace, layout);
    }

    @Override
    protected void addMachineSlots(ItemStackHandlerPlus handler, MachineLayout layout) {
        for (TileEntityMultiLineMachine.Line line : this.machine.lines) {
            int x = layout.lineX[line.index];
            int y = layout.lineY[line.index];
            this.addSlotToContainer(new SlotMachineInputBG(handler, line.firstSlot, x, y, SlotTG.INGOTSLOT_TEX));
            this.addSlotToContainer(new SlotMachineInputBG(handler, line.firstSlot + 1,
                    x + BlastFurnaceLayout.INPUT2_DX, y, SlotFabricator.FABRICATOR_SLOTTEX_POWDER));
            this.addSlotToContainer(new SlotItemHandlerOutput(handler, line.slotOut,
                    x + BlastFurnaceLayout.OUTPUT_DX, y));
            if (line.index == 0) {
                this.addSlotToContainer(new SlotMachineUpgrade(handler, this.machine.upgradeSlot,
                        layout.upgradeX, layout.upgradeY));
            }
        }
    }
}
