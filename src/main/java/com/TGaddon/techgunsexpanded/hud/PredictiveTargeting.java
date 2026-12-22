package com.TGaddon.techgunsexpanded.hud;

import java.util.List;

import javax.annotation.Nullable;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import techguns.Techguns;
import techguns.items.armors.GenericArmor;
import techguns.tileentities.operation.UpgradeBenchRecipes;

/**
 * Predictive Targeting System: a helmet upgrade like the HUD Targeting System
 * (carbon tier, Elite Upgrade Bench only - ContainerTieredUpgradeBench). With
 * it on the helmet and a Techguns gun in the main hand, every moving target in
 * front of the player gets a light-blue circle where to aim so the gun's
 * projectile meets it (lead), PredictiveTargetingClient. Modes (key K or the
 * button in Techguns' inventory tab): all targets, ground only, flying only,
 * off.
 */
public final class PredictiveTargeting {

    public static final String NAME = "predictive_targeting_system";

    public static Enchantment PREDICTIVE_TARGETING;
    public static Item ITEM;

    private PredictiveTargeting() {
    }

    /** preInit. */
    public static void create() {
        PREDICTIVE_TARGETING = new EnchantmentPredictiveTargeting();
        ITEM = new ItemPredictiveTargetingSystem();
    }

    /** postInit: the Upgrade Bench recipe (Elite bench only: requiredTier). */
    public static void addUpgradeRecipe() {
        UpgradeBenchRecipes.addRecipe(new ItemStack(ITEM), PREDICTIVE_TARGETING, 1);
    }

    public static boolean hasUpgrade(EntityPlayer player) {
        ItemStack helmet = player.getItemStackFromSlot(EntityEquipmentSlot.HEAD);
        return !helmet.isEmpty() && EnchantmentHelper.getEnchantmentLevel(PREDICTIVE_TARGETING, helmet) > 0;
    }

    /** The upgrade, as an enchantment: Techguns helmets only, never from a table or a book. */
    public static class EnchantmentPredictiveTargeting extends Enchantment {

        EnchantmentPredictiveTargeting() {
            super(Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_HEAD, new EntityEquipmentSlot[] {EntityEquipmentSlot.HEAD});
            this.setName(TechgunsExpanded.MODID + ".predictive_targeting");
            this.setRegistryName(TechgunsExpanded.MODID, "predictive_targeting");
        }

        @Override
        public int getMaxLevel() {
            return 1;
        }

        @Override
        public boolean canApply(ItemStack stack) {
            return stack.getItem() instanceof GenericArmor
                    && ((ItemArmor) stack.getItem()).armorType == EntityEquipmentSlot.HEAD;
        }

        @Override
        public boolean canApplyAtEnchantingTable(ItemStack stack) {
            return false;
        }

        @Override
        public boolean isAllowedOnBooks() {
            return false;
        }

        @Override
        public boolean isTreasureEnchantment() {
            return true;
        }
    }

    /** The upgrade item. */
    public static class ItemPredictiveTargetingSystem extends Item {

        ItemPredictiveTargetingSystem() {
            this.setUnlocalizedName(NAME);
            this.setRegistryName(TechgunsExpanded.MODID, NAME);
            this.setCreativeTab(Techguns.tabTechgun);
            this.setMaxStackSize(16);
        }

        @Override
        @SuppressWarnings("deprecation")
        public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
            tooltip.add(TextFormatting.GRAY + I18n.translateToLocal("item.predictive_targeting_system.tooltip1"));
            tooltip.add(TextFormatting.GRAY + I18n.translateToLocal("item.predictive_targeting_system.tooltip2"));
            tooltip.add(TextFormatting.DARK_PURPLE + I18n.translateToLocal("item.predictive_targeting_system.tooltip3"));
        }
    }
}
