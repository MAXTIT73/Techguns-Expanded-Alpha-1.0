package com.TGaddon.techgunsexpanded.init;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import techguns.TGSounds;
import techguns.Techguns;
import techguns.tileentities.ChargingStationTileEnt;
import techguns.tileentities.operation.ChargingStationRecipe;
import techguns.tileentities.operation.MachineOperation;

/**
 * Multi-line Charging Station: Techguns' Charging Station
 * (ChargingStationTileEnt) with several independent lines
 * (TileEntityMultiLineMachine), each faster (speed).
 *
 * Each line does what the Charging Station does with its input:
 *  - a Charging Station recipe (ChargingStationRecipe, e.g. empty to full
 *    energy cells): the recipe's energy is put in at the charge rate,
 *    stacked with the stack upgrade;
 *  - an item that holds Forge energy (batteries, power armour): it is
 *    charged directly at the item charge rate, then moved to the output.
 * Both rates are the Charging Station's times speed, so the same energy goes
 * in, speed times as fast. Slots per line: input, output (line 1 and the
 * upgrade slot where the Charging Station has them).
 */
public abstract class TileEntityMultiLineChargingStation extends TileEntityMultiLineMachine {

    /** The Charging Station's energy buffer, per line. */
    public static final int POWER_PER_LINE = 100000;
    private static final float SOUND_VOLUME = 0.35F;

    private int lastSound;

    protected TileEntityMultiLineChargingStation(int lineCount, float speed) {
        // Base time and power are unused: each recipe's time and power come from its energy (ChargeLine).
        super(lineCount, 2, speed, 100, ChargingStationTileEnt.CHARGERATE, POWER_PER_LINE * lineCount);
    }

    @Override
    protected Line createLine(int index, int firstSlot) {
        return new ChargeLine(index, firstSlot);
    }

    public ChargeLine chargeLine(int i) {
        return (ChargeLine) this.lines[i];
    }

    /** Energy per tick a recipe takes (the Charging Station's 800, times speed). */
    public int chargeRate() {
        return Math.round(ChargingStationTileEnt.CHARGERATE * this.speed);
    }

    /** Energy per tick an energy item gets (the Charging Station's 1600, times speed). */
    public int itemChargeRate() {
        return Math.round(ChargingStationTileEnt.ITEMCHARGERATE * this.speed);
    }

    /** Whether any line runs a recipe or charges an item (sound, the renderer). */
    public boolean isActive() {
        for (Line line : this.lines) {
            if (line.isWorking() || ((ChargeLine) line).charging) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void update() {
        super.update();
        if (this.world.isRemote && this.isRedstoneEnabled() && this.isActive()) {
            this.playChargeEffects();
        }
    }

    /** ChargingStationTileEnt.playAmbientSound: the flares round the block and the hum. */
    private void playChargeEffects() {
        EntityPlayer ply = Techguns.proxy.getPlayerClient();
        if (ply != null && this.getDistanceSq(ply.posX, ply.posY, ply.posZ) < 100) {
            int rot = BlockMultiLineFacingMachine.facingOf(this).getHorizontalIndex();
            double x = this.getPos().getX();
            double y = this.getPos().getY() + 0.5D;
            double z = this.getPos().getZ();
            if (rot != 2) {
                Techguns.proxy.createFX("ChargeFlare2", this.world, x + 0.5D, y, z + 0.3D, 0, 0, 0);
            }
            if (rot != 0) {
                Techguns.proxy.createFX("ChargeFlare2", this.world, x + 0.5D, y, z + 0.7D, 0, 0, 0);
            }
            if (rot != 1) {
                Techguns.proxy.createFX("ChargeFlare2", this.world, x + 0.3D, y, z + 0.5D, 0, 0, 0);
            }
            if (rot != 3) {
                Techguns.proxy.createFX("ChargeFlare2", this.world, x + 0.7D, y, z + 0.5D, 0, 0, 0);
            }
        }
        if (this.lastSound > 0) {
            this.lastSound--;
        }
        if (this.lastSound <= 0) {
            this.lastSound = 20;
            this.world.playSound(this.getPos().getX(), this.getPos().getY(), this.getPos().getZ(),
                    TGSounds.CHARGING_STATION_WORK, SoundCategory.BLOCKS, SOUND_VOLUME, 1.0F, false);
        }
    }

    /** One line: the Charging Station's work on its own input and output. */
    public class ChargeLine extends Line {

        /** Charging a Forge energy item (synced for the renderer and the sound). */
        public boolean charging;

        ChargeLine(int index, int firstSlot) {
            super(index, firstSlot);
        }

        public ItemStack input() {
            return this.stackIn(this.firstSlot);
        }

        @Override
        protected boolean isItemValid(int slot, ItemStack item) {
            return !item.isEmpty() && (item.hasCapability(CapabilityEnergy.ENERGY, null)
                    || ChargingStationRecipe.getRecipeFor(item) != null);
        }

        /** ChargingStationTileEnt.checkAndStartOperation (energy items are charged in idleTick instead). */
        @Override
        protected void checkAndStart() {
            ItemStack in = this.input();
            if (in.isEmpty() || in.hasCapability(CapabilityEnergy.ENERGY, null)) {
                return;
            }
            ChargingStationRecipe rec = ChargingStationRecipe.getRecipeFor(in);
            if (rec == null || rec.input.stackSize <= 0) {
                return;
            }
            int multiplier = Math.min(this.maxStack(), in.getCount() / rec.input.stackSize);
            // As many as fit into the output slot.
            while (multiplier > 0 && !this.outputFits(rec.output, multiplier)) {
                multiplier--;
            }
            if (multiplier <= 0) {
                return;
            }
            ItemStack taken = in.copy();
            taken.setCount(rec.input.stackSize);
            MachineOperation operation = new MachineOperation(rec.output.copy(), taken);
            operation.setStackMultiplier(multiplier);
            operation.setPowerPerTick(chargeRate());
            in.shrink(rec.input.stackSize * multiplier);
            inventory.setStackInSlot(this.firstSlot, in.isEmpty() ? ItemStack.EMPTY : in);
            this.start(operation, (int) ((double) rec.chargeAmount / (double) chargeRate()));
        }

        private boolean outputFits(ItemStack output, int multiplier) {
            ItemStack all = output.copy();
            all.setCount(output.getCount() * multiplier);
            return all.getCount() <= all.getMaxStackSize() && this.canOutputHere(all);
        }

        /** The recipe's energy per tick, not per stacked operation (as the Charging Station). */
        @Override
        protected int powerForTick() {
            return chargeRate();
        }

        /** ChargingStationTileEnt.update: charges a Forge energy item, moves it out when full (server). */
        @Override
        protected void idleTick() {
            if (world.isRemote) {
                return;
            }
            ItemStack in = this.input();
            IEnergyStorage item = in.isEmpty() ? null : in.getCapability(CapabilityEnergy.ENERGY, null);
            if (item == null) {
                this.setCharging(false);
                return;
            }
            if (item.receiveEnergy(itemChargeRate(), true) > 0) {
                int max = Math.min(energy.getEnergyStored(), itemChargeRate());
                energy.extractEnergy(item.receiveEnergy(max, false), false);
                this.setCharging(true);
            } else {
                // Full (or takes no more): out it goes, when the output slot is free.
                if (this.stackIn(this.slotOut).isEmpty()) {
                    inventory.setStackInSlot(this.slotOut, in);
                    inventory.setStackInSlot(this.firstSlot, ItemStack.EMPTY);
                }
                this.setCharging(false);
            }
        }

        private void setCharging(boolean charging) {
            if (this.charging != charging) {
                this.charging = charging;
                needUpdate();
            }
        }

        /** Sounds and flares are the machine's (playChargeEffects), once for all lines. */
        @Override
        protected void playSound() {
        }

        @Override
        protected void writeExtra(NBTTagCompound tag) {
            tag.setBoolean("charging", this.charging);
        }

        @Override
        protected void readExtra(NBTTagCompound tag) {
            this.charging = tag.getBoolean("charging");
        }
    }
}
