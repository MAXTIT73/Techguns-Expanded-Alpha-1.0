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
 * HUD Targeting System: an armor upgrade for Techguns helmets, applied at the
 * Elite Upgrade Bench only (ContainerTieredUpgradeBench.requiredTier). With it
 * on the helmet, living things around are outlined like the Glowing effect,
 * through walls up to a distance that halves with every block of solid wall in
 * between (HudTargetingClient). Toggle: key (L by default) or the button in
 * Techguns' inventory tab.
 *
 * As Techguns' armor upgrades, it is an enchantment put on the armor by the
 * Upgrade Bench (UpgradeBenchRecipes): HUD_TARGETING, level 1, from the
 * upgrade item ITEM.
 */
public final class HudTargeting {

    public static final String NAME = "hud_targeting_system";

    /** Bench tier needed (3 = Elite Upgrade Bench). */
    public static final int BENCH_TIER = 3;

    public static Enchantment HUD_TARGETING;
    public static Item ITEM;

    private HudTargeting() {
    }

    /** preInit. */
    public static void create() {
        HUD_TARGETING = new EnchantmentHudTargeting();
        ITEM = new ItemHudTargetingSystem();
    }

    /** postInit: the Upgrade Bench recipe. */
    public static void addUpgradeRecipe() {
        UpgradeBenchRecipes.addRecipe(new ItemStack(ITEM), HUD_TARGETING, 1);
    }

    public static boolean hasUpgrade(EntityPlayer player) {
        ItemStack helmet = player.getItemStackFromSlot(EntityEquipmentSlot.HEAD);
        return !helmet.isEmpty() && EnchantmentHelper.getEnchantmentLevel(HUD_TARGETING, helmet) > 0;
    }

    /** The upgrade, as an enchantment: Techguns helmets only, never from a table or a book. */
    public static class EnchantmentHudTargeting extends Enchantment {

        EnchantmentHudTargeting() {
            super(Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_HEAD, new EntityEquipmentSlot[] {EntityEquipmentSlot.HEAD});
            this.setName(TechgunsExpanded.MODID + ".hud_targeting");
            this.setRegistryName(TechgunsExpanded.MODID, "hud_targeting");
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

    /** The upgrade item (Techguns style: carbon tier-3 frame, light-blue reticle). */
    public static class ItemHudTargetingSystem extends Item {

        ItemHudTargetingSystem() {
            this.setUnlocalizedName(NAME);
            this.setRegistryName(TechgunsExpanded.MODID, NAME);
            this.setCreativeTab(Techguns.tabTechgun);
            this.setMaxStackSize(16);
        }

        @Override
        @SuppressWarnings("deprecation")
        public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
            tooltip.add(TextFormatting.GRAY + I18n.translateToLocal("item.hud_targeting_system.tooltip1"));
            tooltip.add(TextFormatting.GRAY + I18n.translateToLocal("item.hud_targeting_system.tooltip2"));
            tooltip.add(TextFormatting.DARK_PURPLE + I18n.translateToLocal("item.hud_targeting_system.tooltip3"));
        }
    }
}
