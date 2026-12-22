package com.TGaddon.techgunsexpanded.init;

import net.minecraft.item.ItemStack;
import techguns.TGItems;
import techguns.tileentities.FabricatorTileEntMaster;
import techguns.tileentities.operation.FabricatorRecipe;
import techguns.util.ItemStackOreDict;

/**
 * Which Fabricator slot an item may go in - for Techguns' Fabricator (its
 * FabricatorTileEntMaster methods are redirected here by TGEClassTransformer)
 * and ours (TileEntityMultiLineFabricator).
 *
 * Techguns sends every item on the wire / powder / plate whitelist to that
 * slot and only to that slot, and everything else to the main slot. An item
 * that a recipe needs elsewhere could never be put there: Elite Circuit Board
 * ("circuitElite", whitelisted for wires) as the plate of Elite Cybernetic
 * Parts, Advanced Cybernetic Parts (wire of Power Armor Plating Mk2) as its
 * main input, Titanium Ingot (powder of Elite Cybernetic Parts) as the main
 * input of Nether Armor Plating.
 *
 * Now:
 *  - wire / powder / plate slot: items on that slot's whitelist (as before);
 *  - main slot: an item some recipe uses as its main input, or any item on no
 *    whitelist (as before);
 *  - shift-click / hoppers pick, among the slots the item may go in, one that
 *    already holds it, then an empty one that fits a recipe together with what
 *    is already in the other slots, then any empty one (wire, powder, plate,
 *    main - Techguns' order).
 *
 * Slot kinds: 0 main, 1 wires, 2 powder, 3 plate (= Techguns' slot numbers).
 */
public final class FabricatorSlotRules {

    public static final int MAIN = 0, WIRES = 1, POWDER = 2, PLATE = 3;

    private static final int[] FALLBACK_ORDER = {WIRES, POWDER, PLATE, MAIN};

    private FabricatorSlotRules() {
    }

    public static boolean isValid(int kind, ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        switch (kind) {
            case WIRES:
                return FabricatorRecipe.itemStackInList(FabricatorRecipe.items_wireslot, stack);
            case POWDER:
                return FabricatorRecipe.itemStackInList(FabricatorRecipe.items_powderslot, stack);
            case PLATE:
                return FabricatorRecipe.itemStackInList(FabricatorRecipe.items_plateslot, stack);
            case MAIN:
                return usedAsMainInput(stack) || !onAnyWhitelist(stack);
            default:
                return false;
        }
    }

    private static boolean onAnyWhitelist(ItemStack stack) {
        return FabricatorRecipe.itemStackInList(FabricatorRecipe.items_wireslot, stack)
                || FabricatorRecipe.itemStackInList(FabricatorRecipe.items_powderslot, stack)
                || FabricatorRecipe.itemStackInList(FabricatorRecipe.items_plateslot, stack);
    }

    private static boolean usedAsMainInput(ItemStack stack) {
        for (FabricatorRecipe r : FabricatorRecipe.recipes) {
            if (matches(r.inputItem, stack)) {
                return true;
            }
        }
        return false;
    }

    private static ItemStackOreDict part(FabricatorRecipe r, int kind) {
        switch (kind) {
            case MAIN: return r.inputItem;
            case WIRES: return r.wireSlot;
            case POWDER: return r.powderSlot;
            default: return r.plateSlot;
        }
    }

    private static boolean matches(ItemStackOreDict part, ItemStack stack) {
        return part != null && !part.isEmpty() && part.isEqualWithOreDict(stack);
    }

    /** Some recipe has the item in this slot and agrees with what is in the other slots. */
    public static boolean fitsRecipe(int kind, ItemStack stack, ItemStack[] current) {
        for (FabricatorRecipe r : FabricatorRecipe.recipes) {
            if (!matches(part(r, kind), stack)) {
                continue;
            }
            boolean ok = true;
            for (int k = MAIN; k <= PLATE && ok; k++) {
                if (k != kind && !current[k].isEmpty() && !matches(part(r, k), current[k])) {
                    ok = false;
                }
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }

    /** The slot kind (0-3) a shift-clicked / inserted item goes to, or -1. */
    public static int pick(ItemStack stack, ItemStack[] current) {
        for (int k = MAIN; k <= PLATE; k++) {
            ItemStack in = current[k];
            if (!in.isEmpty() && in.getCount() < in.getMaxStackSize()
                    && net.minecraftforge.items.ItemHandlerHelper.canItemStacksStack(in, stack)
                    && isValid(k, stack)) {
                return k;
            }
        }
        for (int k = MAIN; k <= PLATE; k++) {
            if (current[k].isEmpty() && isValid(k, stack) && fitsRecipe(k, stack, current)) {
                return k;
            }
        }
        for (int k : FALLBACK_ORDER) {
            if (current[k].isEmpty() && isValid(k, stack)) {
                return k;
            }
        }
        return -1;
    }

    // ---------------------------------------------- Techguns' Fabricator (ASM hooks)

    /** Replaces FabricatorTileEntMaster.isItemValidForSlot(int, ItemStack). */
    public static boolean masterIsItemValidForSlot(FabricatorTileEntMaster tile, int slot, ItemStack stack) {
        if (slot >= FabricatorTileEntMaster.SLOT_INPUT1 && slot <= FabricatorTileEntMaster.SLOT_PLATE) {
            return isValid(slot, stack);
        }
        return false;
    }

    /** Replaces FabricatorTileEntMaster.getValidSlotForItemInMachine(ItemStack) (shift-click). */
    public static int masterValidSlot(FabricatorTileEntMaster tile, ItemStack stack) {
        if (TGItems.isMachineUpgrade(stack)) {
            return FabricatorTileEntMaster.SLOT_UPGRADE;
        }
        ItemStack[] current = new ItemStack[4];
        for (int k = 0; k < 4; k++) {
            current[k] = tile.getInventory().getStackInSlot(k);
        }
        int k = pick(stack, current);
        // Techguns' own fallback: the main slot (the merge then simply fails).
        return k < 0 ? FabricatorTileEntMaster.SLOT_INPUT1 : k;
    }
}
