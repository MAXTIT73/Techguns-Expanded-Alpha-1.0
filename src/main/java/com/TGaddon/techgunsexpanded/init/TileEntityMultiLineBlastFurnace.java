package com.TGaddon.techgunsexpanded.init;

import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import techguns.tileentities.operation.BlastFurnaceRecipes;
import techguns.tileentities.operation.BlastFurnaceRecipes.BlastFurnaceRecipe;
import techguns.tileentities.operation.MachineOperation;

/**
 * Multi-line Blast Furnace: Techguns' Blast Furnace (BlastFurnaceTileEnt)
 * with several independent lines (TileEntityMultiLineMachine), each faster
 * (speed). Each line runs Techguns' Blast Furnace recipes
 * (BlastFurnaceRecipes): two inputs, one output, the recipe's own time
 * (divided by speed) and power per tick (as the Blast Furnace: times the
 * stack upgrade's multiplier). Slots per line: input 1, input 2, output (line
 * 1 and the upgrade slot where the Blast Furnace has them).
 */
public abstract class TileEntityMultiLineBlastFurnace extends TileEntityMultiLineMachine {

    /** The Blast Furnace's energy buffer, per line. */
    public static final int POWER_PER_LINE = 40000;

    private int effectTicks;

    protected TileEntityMultiLineBlastFurnace(int lineCount, float speed) {
        // Base time and power are unused: each recipe has its own (FurnaceLine).
        super(lineCount, 3, speed, 100, 0, POWER_PER_LINE * lineCount);
    }

    @Override
    protected Line createLine(int index, int firstSlot) {
        return new FurnaceLine(index, firstSlot);
    }

    @Override
    public void update() {
        super.update();
        if (this.world.isRemote && this.isRedstoneEnabled() && this.isWorking()) {
            this.playFurnaceEffects();
        } else {
            this.effectTicks = 0;
        }
    }

    /** BlastFurnaceTileEnt.playAmbientSound, once for all lines: crackle, fire, smoke and flames at the front. */
    private void playFurnaceEffects() {
        this.effectTicks++;
        double x = this.getPos().getX();
        double y = this.getPos().getY();
        double z = this.getPos().getZ();
        if (this.effectTicks % 35 == 0) {
            this.world.playSound(x, y, z, SoundEvents.BLOCK_FURNACE_FIRE_CRACKLE, SoundCategory.BLOCKS,
                    0.75F, 1.0F, true);
        }
        if (this.effectTicks % 20 == 0) {
            float p = this.world.rand.nextFloat() * 0.15F;
            this.world.playSound(x, y, z, SoundEvents.BLOCK_FIRE_AMBIENT, SoundCategory.BLOCKS, 0.75F, 0.5F + p, true);

            EnumFacing facing = BlockMultiLineFacingMachine.facingOf(this);
            double d0 = x + 0.5D;
            double d1 = y + this.world.rand.nextDouble() * 6.0D / 16.0D + 3.0D / 16.0D;
            double d2 = z + 0.5D;
            double d4 = this.world.rand.nextDouble() * 0.6D - 0.3D;
            // Out of the front, anywhere along it.
            double px;
            double pz;
            switch (facing) {
                case WEST:
                    px = d0 - 0.52D;
                    pz = d2 + d4;
                    break;
                case EAST:
                    px = d0 + 0.52D;
                    pz = d2 + d4;
                    break;
                case NORTH:
                    px = d0 + d4;
                    pz = d2 - 0.52D;
                    break;
                default:
                    px = d0 + d4;
                    pz = d2 + 0.52D;
                    break;
            }
            this.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, px, d1, pz, 0.0D, 0.0D, 0.0D);
            this.world.spawnParticle(EnumParticleTypes.FLAME, px, d1, pz, 0.0D, 0.0D, 0.0D);
        }
    }

    /** One line: the Blast Furnace's work on its own two inputs and output. */
    public class FurnaceLine extends Line {

        FurnaceLine(int index, int firstSlot) {
            super(index, firstSlot);
        }

        @Override
        protected boolean isItemValid(int slot, ItemStack item) {
            if (slot == this.firstSlot) {
                return BlastFurnaceRecipes.hasRecipeWithInputForSlot(item, 0);
            }
            if (slot == this.firstSlot + 1) {
                return BlastFurnaceRecipes.hasRecipeWithInputForSlot(item, 1);
            }
            return false;
        }

        /** BlastFurnaceTileEnt.checkAndStartOperation for this line's slots. */
        @Override
        protected void checkAndStart() {
            ItemStack in1 = this.stackIn(this.firstSlot);
            ItemStack in2 = this.stackIn(this.firstSlot + 1);
            if (in1.isEmpty() || in2.isEmpty()) {
                return;
            }
            BlastFurnaceRecipe recipe = null;
            for (BlastFurnaceRecipe r : BlastFurnaceRecipes.getRecipes()) {
                if (r.isValidInput(in1, in2)) {
                    recipe = r;
                    break;
                }
            }
            if (recipe == null) {
                return;
            }
            // The most operations at once the upgrade, the inputs and the output slot allow.
            int multiplier = 0;
            for (int m = this.maxStack(); m >= 1; m--) {
                if (in1.getCount() >= recipe.amount1 * m && in2.getCount() >= recipe.amount2 * m
                        && this.outputFits(recipe.output, m)) {
                    multiplier = m;
                    break;
                }
            }
            if (multiplier == 0) {
                return;
            }
            ItemStack taken1 = in1.copy();
            taken1.setCount(recipe.amount1);
            ItemStack taken2 = in2.copy();
            taken2.setCount(recipe.amount2);
            java.util.ArrayList<ItemStack> inputs = new java.util.ArrayList<>();
            inputs.add(taken1);
            inputs.add(taken2);
            java.util.ArrayList<ItemStack> outputs = new java.util.ArrayList<>();
            outputs.add(recipe.output.copy());
            MachineOperation operation = new MachineOperation(inputs, outputs, new java.util.ArrayList<>(),
                    new java.util.ArrayList<>(), multiplier);
            operation.setPowerPerTick(recipe.powerPerTick);

            in1.shrink(recipe.amount1 * multiplier);
            in2.shrink(recipe.amount2 * multiplier);
            inventory.setStackInSlot(this.firstSlot, in1.isEmpty() ? ItemStack.EMPTY : in1);
            inventory.setStackInSlot(this.firstSlot + 1, in2.isEmpty() ? ItemStack.EMPTY : in2);
            this.start(operation, Math.round(recipe.duration / speed));
        }

        private boolean outputFits(ItemStack output, int multiplier) {
            ItemStack all = output.copy();
            all.setCount(output.getCount() * multiplier);
            return all.getCount() <= all.getMaxStackSize() && this.canOutputHere(all);
        }

        /** The recipe's power per tick, times the stack multiplier (MachineOperation.getPowerPerTick). */
        @Override
        protected int powerForTick() {
            return this.operation.getPowerPerTick();
        }

        /** Sounds and flames are the machine's (playFurnaceEffects), once for all lines. */
        @Override
        protected void playSound() {
        }
    }
}
