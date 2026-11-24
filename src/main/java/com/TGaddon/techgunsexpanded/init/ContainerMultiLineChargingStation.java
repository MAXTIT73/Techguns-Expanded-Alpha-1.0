package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.InventoryPlayer;
import techguns.gui.widgets.SlotItemHandlerOutput;
import techguns.gui.widgets.SlotMachineInput;
import techguns.gui.widgets.SlotMachineUpgrade;
import techguns.tileentities.operation.ItemStackHandlerPlus;

/** Multi-line Charging Station window slots: input and output once per line (ChargingStationLayout), the upgrade slot. */
public class ContainerMultiLineChargingStation extends ContainerMultiLineMachine {

    public ContainerMultiLineChargingStation(InventoryPlayer player, TileEntityMultiLineChargingStation station,
                                             ChargingStationLayout layout) {
        super(player, station, layout);
    }

    @Override
    protected void addMachineSlots(ItemStackHandlerPlus handler, MachineLayout layout) {
        for (TileEntityMultiLineMachine.Line line : this.machine.lines) {
            int x = layout.lineX[line.index];
            int y = layout.lineY[line.index];
            this.addSlotToContainer(new SlotMachineInput(handler, line.firstSlot, x, y));
            this.addSlotToContainer(new SlotItemHandlerOutput(handler, line.slotOut,
                    x + ChargingStationLayout.OUTPUT_DX, y));
            if (line.index == 0) {
                this.addSlotToContainer(new SlotMachineUpgrade(handler, this.machine.upgradeSlot,
                        layout.upgradeX, layout.upgradeY));
            }
        }
    }
}
