package com.TGaddon.techgunsexpanded.weapons;

import java.util.List;

import javax.annotation.Nullable;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import techguns.Techguns;
import techguns.api.tginventory.ITGSpecialSlot;
import techguns.api.tginventory.TGSlotType;

/**
 * Special Railgun Sniper Rifle ammo (Barricade Piercing, Homing, Antimatter):
 * one ammo variant of ModWeapons.RAILGUN_AMMO each. An ammo-slot item like
 * Techguns' Gauss Rifle Slugs, so the ammo-change crafting recipe (railgun +
 * ammo) recognises it. Tooltip lines: techguns_expanded.tooltip.NAME.1..n.
 */
public class ItemRailgunAmmo extends Item implements ITGSpecialSlot {

    private final String name;
    private final int tooltipLines;

    public ItemRailgunAmmo(String name, int tooltipLines) {
        this.name = name;
        this.tooltipLines = tooltipLines;
        this.setRegistryName(TechgunsExpanded.MODID, name);
        this.setUnlocalizedName(TechgunsExpanded.MODID + "." + name);
        this.setCreativeTab(Techguns.tabTechgun);
    }

    @Override
    public TGSlotType getSlot(ItemStack item) {
        return TGSlotType.AMMOSLOT;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        for (int i = 1; i <= this.tooltipLines; i++) {
            tooltip.add(TextFormatting.GRAY + I18n.format("techguns_expanded.tooltip." + this.name + "." + i));
        }
    }
}
