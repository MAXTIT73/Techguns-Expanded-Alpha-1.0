package com.TGaddon.techgunsexpanded.jei;

import com.TGaddon.techgunsexpanded.init.AmmoPressLayout;
import com.TGaddon.techgunsexpanded.init.BlastFurnaceLayout;
import com.TGaddon.techgunsexpanded.init.FabricatorLayout;
import com.TGaddon.techgunsexpanded.init.GuiAdvancedFabricator;
import com.TGaddon.techgunsexpanded.init.GuiProfessionalFabricator;
import com.TGaddon.techgunsexpanded.init.GuiEliteFabricator;
import com.TGaddon.techgunsexpanded.init.ContainerTieredGrinder;
import com.TGaddon.techgunsexpanded.init.GuiAdvancedGrinder;
import com.TGaddon.techgunsexpanded.init.GuiProfessionalGrinder;
import com.TGaddon.techgunsexpanded.init.GuiEliteGrinder;
import com.TGaddon.techgunsexpanded.init.GuiAdvancedBlastFurnace;
import com.TGaddon.techgunsexpanded.init.GuiProfessionalBlastFurnace;
import com.TGaddon.techgunsexpanded.init.GuiEliteBlastFurnace;
import com.TGaddon.techgunsexpanded.init.ChargingStationLayout;
import com.TGaddon.techgunsexpanded.init.GuiAdvancedChargingStation;
import com.TGaddon.techgunsexpanded.init.GuiProfessionalChargingStation;
import com.TGaddon.techgunsexpanded.init.GuiEliteChargingStation;
import com.TGaddon.techgunsexpanded.init.GuiAdvancedAmmoPress;
import com.TGaddon.techgunsexpanded.init.GuiAdvancedMetalPress;
import com.TGaddon.techgunsexpanded.init.GuiEliteAmmoPress;
import com.TGaddon.techgunsexpanded.init.GuiProfessionalAmmoPress;
import com.TGaddon.techgunsexpanded.init.GuiEliteMetalPress;
import com.TGaddon.techgunsexpanded.init.GuiProfessionalMetalPress;
import com.TGaddon.techgunsexpanded.init.MachineLayout;
import com.TGaddon.techgunsexpanded.init.MetalPressLayout;
import com.TGaddon.techgunsexpanded.init.ModBlocks;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;

/**
 * JEI support for this mod's machines (found by JEI through @JEIPlugin; only
 * loaded when JEI is installed).
 *
 * Multi-line machines use the Techguns machine's recipes, so they hook into
 * Techguns' own JEI categories ("techguns.metalpress", "techguns.ammopress"):
 *  - clicking a line's progress arrow shows the machine's recipes, as on the
 *    Techguns machine (Techguns registers that area for its own windows only;
 *    JEI matches the window's exact class);
 *  - the machines are listed as machines for those recipes.
 */
@JEIPlugin
public class TGEJeiPlugin implements IModPlugin {

    /** Techguns' Metal Press recipe category (TGJeiPlugin.METAL_PRESS). */
    public static final String TECHGUNS_METAL_PRESS = "techguns.metalpress";
    /** Techguns' Ammo Press recipe category (TGJeiPlugin.AMMO_PRESS). */
    public static final String TECHGUNS_AMMO_PRESS = "techguns.ammopress";
    /** Techguns' Charging Station recipe category (TGJeiPlugin.CHARGING_STATION). */
    public static final String TECHGUNS_CHARGING_STATION = "techguns.chargingstation";
    /** Techguns' Blast Furnace recipe category (TGJeiPlugin.BLAST_FURNACE). */
    public static final String TECHGUNS_BLAST_FURNACE = "techguns.blastfurnace";
    /** Techguns' Grinder recipe category (TGJeiPlugin.GRINDER). */
    public static final String TECHGUNS_GRINDER = "techguns.grinder";

    /** Techguns' Upgrade Bench recipe category (TGJeiPlugin.UPGRADE_BENCH). */
    public static final String TECHGUNS_UPGRADE_BENCH = "techguns.upgradebench";
    /** Techguns' Fabricator recipe category (TGJeiPlugin.FABRICATOR). */
    public static final String TECHGUNS_FABRICATOR = "techguns.fabricator";

    @Override
    public void register(IModRegistry registry) {
        addArrows(registry, GuiAdvancedMetalPress.class, MetalPressLayout.ADVANCED, TECHGUNS_METAL_PRESS);
        addArrows(registry, GuiProfessionalMetalPress.class, MetalPressLayout.PROFESSIONAL, TECHGUNS_METAL_PRESS);
        addArrows(registry, GuiEliteMetalPress.class, MetalPressLayout.ELITE, TECHGUNS_METAL_PRESS);
        addArrows(registry, GuiAdvancedAmmoPress.class, AmmoPressLayout.ADVANCED, TECHGUNS_AMMO_PRESS);
        addArrows(registry, GuiProfessionalAmmoPress.class, AmmoPressLayout.PROFESSIONAL, TECHGUNS_AMMO_PRESS);
        addArrows(registry, GuiEliteAmmoPress.class, AmmoPressLayout.ELITE, TECHGUNS_AMMO_PRESS);
        addChargingArrows(registry, GuiAdvancedChargingStation.class, ChargingStationLayout.ADVANCED);
        addChargingArrows(registry, GuiProfessionalChargingStation.class, ChargingStationLayout.PROFESSIONAL);
        addChargingArrows(registry, GuiEliteChargingStation.class, ChargingStationLayout.ELITE);
        addFurnaceArrows(registry, GuiAdvancedBlastFurnace.class, BlastFurnaceLayout.ADVANCED);
        addFurnaceArrows(registry, GuiProfessionalBlastFurnace.class, BlastFurnaceLayout.PROFESSIONAL);
        addFurnaceArrows(registry, GuiEliteBlastFurnace.class, BlastFurnaceLayout.ELITE);
        // The Upgrade Benches (Techguns' own now opens GuiTieredUpgradeBench):
        // Techguns' click area between the slots.
        registry.addRecipeClickArea(com.TGaddon.techgunsexpanded.init.GuiTieredUpgradeBench.class, 73, 40, 38, 30, TECHGUNS_UPGRADE_BENCH);
        registry.addRecipeClickArea(com.TGaddon.techgunsexpanded.init.GuiUpgradeBench.class, 73, 40, 38, 30, TECHGUNS_UPGRADE_BENCH);
        registry.addRecipeClickArea(com.TGaddon.techgunsexpanded.init.GuiEliteUpgradeBench.class, 73, 40, 38, 30, TECHGUNS_UPGRADE_BENCH);

        // The Grinders: the click area round their arrows (as TGJeiPlugin for the Grinder).
        registry.addRecipeClickArea(GuiAdvancedGrinder.class, ContainerTieredGrinder.ARROW_X - 1, ContainerTieredGrinder.ARROW_Y - 1, 43, 23, TECHGUNS_GRINDER);
        registry.addRecipeClickArea(GuiProfessionalGrinder.class, ContainerTieredGrinder.ARROW_X - 1, ContainerTieredGrinder.ARROW_Y - 1, 43, 23, TECHGUNS_GRINDER);
        // The Fabricators: the whole arrow background of each line.
        addFabricatorArrows(registry, GuiAdvancedFabricator.class, FabricatorLayout.ADVANCED);
        addFabricatorArrows(registry, GuiProfessionalFabricator.class, FabricatorLayout.PROFESSIONAL);
        addFabricatorArrows(registry, GuiEliteFabricator.class, FabricatorLayout.ELITE);
        registry.addRecipeClickArea(GuiEliteGrinder.class, ContainerTieredGrinder.ARROW_X - 1, ContainerTieredGrinder.ARROW_Y - 1, 43, 23, TECHGUNS_GRINDER);

        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_METAL_PRESS), TECHGUNS_METAL_PRESS);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.PROFESSIONAL_METAL_PRESS), TECHGUNS_METAL_PRESS);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_METAL_PRESS), TECHGUNS_METAL_PRESS);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_AMMO_PRESS), TECHGUNS_AMMO_PRESS);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.PROFESSIONAL_AMMO_PRESS), TECHGUNS_AMMO_PRESS);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_AMMO_PRESS), TECHGUNS_AMMO_PRESS);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_CHARGING_STATION), TECHGUNS_CHARGING_STATION);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.PROFESSIONAL_CHARGING_STATION), TECHGUNS_CHARGING_STATION);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_CHARGING_STATION), TECHGUNS_CHARGING_STATION);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_BLAST_FURNACE), TECHGUNS_BLAST_FURNACE);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.PROFESSIONAL_BLAST_FURNACE), TECHGUNS_BLAST_FURNACE);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_BLAST_FURNACE), TECHGUNS_BLAST_FURNACE);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_GRINDER), TECHGUNS_GRINDER);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.PROFESSIONAL_GRINDER), TECHGUNS_GRINDER);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_GRINDER), TECHGUNS_GRINDER);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_FABRICATOR_CONTROLLER), TECHGUNS_FABRICATOR);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.PROFESSIONAL_FABRICATOR_CONTROLLER), TECHGUNS_FABRICATOR);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_FABRICATOR_CONTROLLER), TECHGUNS_FABRICATOR);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.UPGRADE_BENCH), TECHGUNS_UPGRADE_BENCH);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_UPGRADE_BENCH), TECHGUNS_UPGRADE_BENCH);
    }

    /** Each line's progress arrow opens the machine's recipes, as on the Techguns machine. */
    private static void addArrows(IModRegistry registry, Class<? extends GuiContainer> gui,
                                  MachineLayout layout, String category) {
        for (int i = 0; i < layout.lineX.length; i++) {
            registry.addRecipeClickArea(gui, layout.lineX[i] + layout.arrowDX, layout.lineY[i] + layout.arrowDY,
                    MachineLayout.ARROW_W, MachineLayout.ARROW_CLICK_H, category);
        }
    }

    /** The Charging Station's lightning arrows (Techguns' click area round each). */
    private static void addChargingArrows(IModRegistry registry, Class<? extends GuiContainer> gui,
                                          ChargingStationLayout layout) {
        for (int i = 0; i < layout.lineX.length; i++) {
            registry.addRecipeClickArea(gui, layout.lineX[i] + ChargingStationLayout.CLICK_DX,
                    layout.lineY[i] + ChargingStationLayout.CLICK_DY, ChargingStationLayout.CLICK_W,
                    ChargingStationLayout.CLICK_H, TECHGUNS_CHARGING_STATION);
        }
    }

    /** The Blast Furnace's arrows (the whole arrow background of each line). */
    private static void addFurnaceArrows(IModRegistry registry, Class<? extends GuiContainer> gui,
                                         BlastFurnaceLayout layout) {
        for (int i = 0; i < layout.lineX.length; i++) {
            registry.addRecipeClickArea(gui, layout.lineX[i] + BlastFurnaceLayout.ARROW_BG_DX,
                    layout.lineY[i] + BlastFurnaceLayout.ARROW_BG_DY, BlastFurnaceLayout.ARROW_BG_W,
                    BlastFurnaceLayout.ARROW_BG_H, TECHGUNS_BLAST_FURNACE);
        }
    }

    /** The Fabricator's arrows (the whole arrow background of each line). */
    private static void addFabricatorArrows(IModRegistry registry, Class<? extends GuiContainer> gui,
                                            FabricatorLayout layout) {
        for (int i = 0; i < layout.lineX.length; i++) {
            registry.addRecipeClickArea(gui, layout.lineX[i] + FabricatorLayout.ARROW_BG_DX,
                    layout.lineY[i] + FabricatorLayout.ARROW_BG_DY, FabricatorLayout.ARROW_BG_W,
                    FabricatorLayout.ARROW_BG_H, TECHGUNS_FABRICATOR);
        }
    }
}
