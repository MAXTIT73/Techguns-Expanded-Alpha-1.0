package com.TGaddon.techgunsexpanded.init;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemBlock;
import techguns.Techguns;

public class ModBlocks {

    public static Block TUNGSTEN_CARBIDE_ORE;
    public static Block TUNGSTEN_CARBIDE_BLOCK;
    public static Block FUEL_GENERATOR;
    public static Block FUEL_GENERATOR_MK2;
    public static Block FUEL_GENERATOR_MK3;
    public static Block FUEL_GENERATOR_MK4;
    public static Block FUEL_GENERATOR_MK5;
    public static Block FUEL_GENERATOR_MK6;
    public static Block FUEL_GENERATOR_CREATIVE;
    public static Block ENRICHED_URANIUM_BLOCK;
    public static Block CREATIVE_MECHANISM_BLOCK;
    public static Block ADVANCED_METAL_PRESS;
    public static Block PROFESSIONAL_METAL_PRESS;
    public static Block ELITE_METAL_PRESS;
    public static Block ADVANCED_AMMO_PRESS;
    public static Block PROFESSIONAL_AMMO_PRESS;
    public static Block ELITE_AMMO_PRESS;
    public static Block ADVANCED_CHARGING_STATION;
    public static Block PROFESSIONAL_CHARGING_STATION;
    public static Block ELITE_CHARGING_STATION;
    public static Block ADVANCED_BLAST_FURNACE;
    public static Block PROFESSIONAL_BLAST_FURNACE;
    public static Block ELITE_BLAST_FURNACE;
    public static Block ADVANCED_GRINDER;
    public static Block PROFESSIONAL_GRINDER;
    public static Block ELITE_GRINDER;
    public static Block ADVANCED_FABRICATOR_CONTROLLER;
    public static Block ADVANCED_FABRICATOR_HOUSING;
    public static Block PROFESSIONAL_FABRICATOR_CONTROLLER;
    public static Block PROFESSIONAL_FABRICATOR_HOUSING;
    public static Block ELITE_FABRICATOR_CONTROLLER;
    public static Block ELITE_FABRICATOR_HOUSING;
    public static Block UPGRADE_BENCH;
    public static Block ELITE_UPGRADE_BENCH;
    public static Block DOOR_CHARGE;

    public static ItemBlock TUNGSTEN_CARBIDE_ORE_ITEM;
    public static ItemBlock TUNGSTEN_CARBIDE_BLOCK_ITEM;
    public static ItemBlock FUEL_GENERATOR_ITEM;
    public static ItemBlock FUEL_GENERATOR_MK2_ITEM;
    public static ItemBlock FUEL_GENERATOR_MK3_ITEM;
    public static ItemBlock FUEL_GENERATOR_MK4_ITEM;
    public static ItemBlock FUEL_GENERATOR_MK5_ITEM;
    public static ItemBlock FUEL_GENERATOR_MK6_ITEM;
    public static ItemBlock FUEL_GENERATOR_CREATIVE_ITEM;
    public static ItemBlock ENRICHED_URANIUM_BLOCK_ITEM;
    public static ItemBlock CREATIVE_MECHANISM_BLOCK_ITEM;
    public static ItemBlock ADVANCED_METAL_PRESS_ITEM;
    public static ItemBlock PROFESSIONAL_METAL_PRESS_ITEM;
    public static ItemBlock ELITE_METAL_PRESS_ITEM;
    public static ItemBlock ADVANCED_AMMO_PRESS_ITEM;
    public static ItemBlock PROFESSIONAL_AMMO_PRESS_ITEM;
    public static ItemBlock ELITE_AMMO_PRESS_ITEM;
    public static ItemBlock ADVANCED_CHARGING_STATION_ITEM;
    public static ItemBlock PROFESSIONAL_CHARGING_STATION_ITEM;
    public static ItemBlock ELITE_CHARGING_STATION_ITEM;
    public static ItemBlock ADVANCED_BLAST_FURNACE_ITEM;
    public static ItemBlock PROFESSIONAL_BLAST_FURNACE_ITEM;
    public static ItemBlock ELITE_BLAST_FURNACE_ITEM;
    public static ItemBlock ADVANCED_GRINDER_ITEM;
    public static ItemBlock PROFESSIONAL_GRINDER_ITEM;
    public static ItemBlock ELITE_GRINDER_ITEM;
    public static ItemBlock ADVANCED_FABRICATOR_CONTROLLER_ITEM;
    public static ItemBlock ADVANCED_FABRICATOR_HOUSING_ITEM;
    public static ItemBlock PROFESSIONAL_FABRICATOR_CONTROLLER_ITEM;
    public static ItemBlock PROFESSIONAL_FABRICATOR_HOUSING_ITEM;
    public static ItemBlock ELITE_FABRICATOR_CONTROLLER_ITEM;
    public static ItemBlock ELITE_FABRICATOR_HOUSING_ITEM;
    public static ItemBlock UPGRADE_BENCH_ITEM;
    public static ItemBlock ELITE_UPGRADE_BENCH_ITEM;
    public static ItemBlock DOOR_CHARGE_ITEM;

    public static void register() {
        TUNGSTEN_CARBIDE_ORE = new Block(Material.ROCK)
                .setUnlocalizedName("tungsten_carbide_ore")
                .setRegistryName(TechgunsExpanded.MODID, "tungsten_carbide_ore")
                .setHardness(3.0f)
                .setResistance(5.0f)
                .setCreativeTab(Techguns.tabTechgun);

        // Diamond pickaxe or better. Level 3 = diamond (0 wood/gold, 1 stone, 2 iron).
        // setHarvestLevel returns void in 1.12.2, so it cannot be chained above.
        TUNGSTEN_CARBIDE_ORE.setHarvestLevel("pickaxe", 3);

        TUNGSTEN_CARBIDE_BLOCK = new Block(Material.IRON)
                .setUnlocalizedName("tungsten_carbide_block")
                .setRegistryName(TechgunsExpanded.MODID, "tungsten_carbide_block")
                .setHardness(5.0f)
                .setResistance(9000.0f)
                .setCreativeTab(Techguns.tabTechgun);

        TUNGSTEN_CARBIDE_ORE_ITEM = new ItemBlock(TUNGSTEN_CARBIDE_ORE);
        TUNGSTEN_CARBIDE_ORE_ITEM.setRegistryName(TUNGSTEN_CARBIDE_ORE.getRegistryName());

        TUNGSTEN_CARBIDE_BLOCK_ITEM = new ItemBlock(TUNGSTEN_CARBIDE_BLOCK);
        TUNGSTEN_CARBIDE_BLOCK_ITEM.setRegistryName(TUNGSTEN_CARBIDE_BLOCK.getRegistryName());

        FUEL_GENERATOR = new BlockFuelGenerator();
        FUEL_GENERATOR_ITEM = new ItemBlock(FUEL_GENERATOR);
        FUEL_GENERATOR_ITEM.setRegistryName(FUEL_GENERATOR.getRegistryName());

        FUEL_GENERATOR_MK2 = new BlockFuelGeneratorMk2();
        FUEL_GENERATOR_MK2_ITEM = new ItemBlock(FUEL_GENERATOR_MK2);
        FUEL_GENERATOR_MK2_ITEM.setRegistryName(FUEL_GENERATOR_MK2.getRegistryName());

        FUEL_GENERATOR_MK3 = new BlockFuelGeneratorMk3();
        FUEL_GENERATOR_MK3_ITEM = new ItemBlock(FUEL_GENERATOR_MK3);
        FUEL_GENERATOR_MK3_ITEM.setRegistryName(FUEL_GENERATOR_MK3.getRegistryName());

        FUEL_GENERATOR_MK4 = new BlockFuelGeneratorMk4();
        FUEL_GENERATOR_MK4_ITEM = new ItemBlock(FUEL_GENERATOR_MK4);
        FUEL_GENERATOR_MK4_ITEM.setRegistryName(FUEL_GENERATOR_MK4.getRegistryName());

        FUEL_GENERATOR_MK5 = new BlockFuelGeneratorMk5();
        FUEL_GENERATOR_MK5_ITEM = new ItemBlock(FUEL_GENERATOR_MK5);
        FUEL_GENERATOR_MK5_ITEM.setRegistryName(FUEL_GENERATOR_MK5.getRegistryName());

        FUEL_GENERATOR_MK6 = new BlockFuelGeneratorMk6();
        FUEL_GENERATOR_MK6_ITEM = new ItemBlock(FUEL_GENERATOR_MK6);
        FUEL_GENERATOR_MK6_ITEM.setRegistryName(FUEL_GENERATOR_MK6.getRegistryName());

        FUEL_GENERATOR_CREATIVE = new BlockFuelGeneratorCreative();
        FUEL_GENERATOR_CREATIVE_ITEM = new ItemBlock(FUEL_GENERATOR_CREATIVE);
        FUEL_GENERATOR_CREATIVE_ITEM.setRegistryName(FUEL_GENERATOR_CREATIVE.getRegistryName());

        ENRICHED_URANIUM_BLOCK = new Block(Material.IRON)
                .setUnlocalizedName("enriched_uranium_block")
                .setRegistryName(TechgunsExpanded.MODID, "enriched_uranium_block")
                .setHardness(5.0f)
                .setResistance(10.0f)
                .setCreativeTab(Techguns.tabTechgun);

        ENRICHED_URANIUM_BLOCK_ITEM = new ItemBlock(ENRICHED_URANIUM_BLOCK);
        ENRICHED_URANIUM_BLOCK_ITEM.setRegistryName(ENRICHED_URANIUM_BLOCK.getRegistryName());

        // Diamond block hardness (5.0), 2x obsidian blast resistance (6000 * 2 = 12000)
        CREATIVE_MECHANISM_BLOCK = new Block(Material.IRON)
                .setUnlocalizedName("creative_mechanism_block")
                .setRegistryName(TechgunsExpanded.MODID, "creative_mechanism_block")
                .setHardness(5.0f)
                .setResistance(12000.0f)
                .setCreativeTab(Techguns.tabTechgun);

        CREATIVE_MECHANISM_BLOCK_ITEM = new ItemBlock(CREATIVE_MECHANISM_BLOCK);
        CREATIVE_MECHANISM_BLOCK_ITEM.setRegistryName(CREATIVE_MECHANISM_BLOCK.getRegistryName());

        ADVANCED_METAL_PRESS = new BlockAdvancedMetalPress();
        ADVANCED_METAL_PRESS_ITEM = new ItemBlock(ADVANCED_METAL_PRESS);
        ADVANCED_METAL_PRESS_ITEM.setRegistryName(ADVANCED_METAL_PRESS.getRegistryName());

        PROFESSIONAL_METAL_PRESS = new BlockProfessionalMetalPress();
        PROFESSIONAL_METAL_PRESS_ITEM = new ItemBlock(PROFESSIONAL_METAL_PRESS);
        PROFESSIONAL_METAL_PRESS_ITEM.setRegistryName(PROFESSIONAL_METAL_PRESS.getRegistryName());

        ELITE_METAL_PRESS = new BlockEliteMetalPress();
        ELITE_METAL_PRESS_ITEM = new ItemBlock(ELITE_METAL_PRESS);
        ELITE_METAL_PRESS_ITEM.setRegistryName(ELITE_METAL_PRESS.getRegistryName());

        ADVANCED_AMMO_PRESS = new BlockAdvancedAmmoPress();
        ADVANCED_AMMO_PRESS_ITEM = new ItemBlock(ADVANCED_AMMO_PRESS);
        ADVANCED_AMMO_PRESS_ITEM.setRegistryName(ADVANCED_AMMO_PRESS.getRegistryName());

        PROFESSIONAL_AMMO_PRESS = new BlockProfessionalAmmoPress();
        PROFESSIONAL_AMMO_PRESS_ITEM = new ItemBlock(PROFESSIONAL_AMMO_PRESS);
        PROFESSIONAL_AMMO_PRESS_ITEM.setRegistryName(PROFESSIONAL_AMMO_PRESS.getRegistryName());

        ELITE_AMMO_PRESS = new BlockEliteAmmoPress();
        ELITE_AMMO_PRESS_ITEM = new ItemBlock(ELITE_AMMO_PRESS);
        ELITE_AMMO_PRESS_ITEM.setRegistryName(ELITE_AMMO_PRESS.getRegistryName());

        ADVANCED_CHARGING_STATION = new BlockAdvancedChargingStation();
        ADVANCED_CHARGING_STATION_ITEM = new ItemBlock(ADVANCED_CHARGING_STATION);
        ADVANCED_CHARGING_STATION_ITEM.setRegistryName(ADVANCED_CHARGING_STATION.getRegistryName());

        PROFESSIONAL_CHARGING_STATION = new BlockProfessionalChargingStation();
        PROFESSIONAL_CHARGING_STATION_ITEM = new ItemBlock(PROFESSIONAL_CHARGING_STATION);
        PROFESSIONAL_CHARGING_STATION_ITEM.setRegistryName(PROFESSIONAL_CHARGING_STATION.getRegistryName());

        ELITE_CHARGING_STATION = new BlockEliteChargingStation();
        ELITE_CHARGING_STATION_ITEM = new ItemBlock(ELITE_CHARGING_STATION);
        ELITE_CHARGING_STATION_ITEM.setRegistryName(ELITE_CHARGING_STATION.getRegistryName());

        ADVANCED_BLAST_FURNACE = new BlockAdvancedBlastFurnace();
        ADVANCED_BLAST_FURNACE_ITEM = new ItemBlock(ADVANCED_BLAST_FURNACE);
        ADVANCED_BLAST_FURNACE_ITEM.setRegistryName(ADVANCED_BLAST_FURNACE.getRegistryName());

        PROFESSIONAL_BLAST_FURNACE = new BlockProfessionalBlastFurnace();
        PROFESSIONAL_BLAST_FURNACE_ITEM = new ItemBlock(PROFESSIONAL_BLAST_FURNACE);
        PROFESSIONAL_BLAST_FURNACE_ITEM.setRegistryName(PROFESSIONAL_BLAST_FURNACE.getRegistryName());

        ELITE_BLAST_FURNACE = new BlockEliteBlastFurnace();
        ELITE_BLAST_FURNACE_ITEM = new ItemBlock(ELITE_BLAST_FURNACE);
        ELITE_BLAST_FURNACE_ITEM.setRegistryName(ELITE_BLAST_FURNACE.getRegistryName());

        ADVANCED_GRINDER = new BlockAdvancedGrinder();
        ADVANCED_GRINDER_ITEM = new ItemBlock(ADVANCED_GRINDER);
        ADVANCED_GRINDER_ITEM.setRegistryName(ADVANCED_GRINDER.getRegistryName());

        PROFESSIONAL_GRINDER = new BlockProfessionalGrinder();
        PROFESSIONAL_GRINDER_ITEM = new ItemBlock(PROFESSIONAL_GRINDER);
        PROFESSIONAL_GRINDER_ITEM.setRegistryName(PROFESSIONAL_GRINDER.getRegistryName());

        ELITE_GRINDER = new BlockEliteGrinder();
        ELITE_GRINDER_ITEM = new ItemBlock(ELITE_GRINDER);
        ELITE_GRINDER_ITEM.setRegistryName(ELITE_GRINDER.getRegistryName());

        ADVANCED_FABRICATOR_CONTROLLER = new BlockAdvancedFabricatorController();
        ADVANCED_FABRICATOR_CONTROLLER_ITEM = new ItemBlock(ADVANCED_FABRICATOR_CONTROLLER);
        ADVANCED_FABRICATOR_CONTROLLER_ITEM.setRegistryName(ADVANCED_FABRICATOR_CONTROLLER.getRegistryName());
        ADVANCED_FABRICATOR_HOUSING = new BlockFabricatorHousing("advanced_fabricator_housing");
        ADVANCED_FABRICATOR_HOUSING_ITEM = new ItemBlock(ADVANCED_FABRICATOR_HOUSING);
        ADVANCED_FABRICATOR_HOUSING_ITEM.setRegistryName(ADVANCED_FABRICATOR_HOUSING.getRegistryName());

        PROFESSIONAL_FABRICATOR_CONTROLLER = new BlockProfessionalFabricatorController();
        PROFESSIONAL_FABRICATOR_CONTROLLER_ITEM = new ItemBlock(PROFESSIONAL_FABRICATOR_CONTROLLER);
        PROFESSIONAL_FABRICATOR_CONTROLLER_ITEM.setRegistryName(PROFESSIONAL_FABRICATOR_CONTROLLER.getRegistryName());
        PROFESSIONAL_FABRICATOR_HOUSING = new BlockFabricatorHousing("professional_fabricator_housing");
        PROFESSIONAL_FABRICATOR_HOUSING_ITEM = new ItemBlock(PROFESSIONAL_FABRICATOR_HOUSING);
        PROFESSIONAL_FABRICATOR_HOUSING_ITEM.setRegistryName(PROFESSIONAL_FABRICATOR_HOUSING.getRegistryName());

        ELITE_FABRICATOR_CONTROLLER = new BlockEliteFabricatorController();
        ELITE_FABRICATOR_CONTROLLER_ITEM = new ItemBlock(ELITE_FABRICATOR_CONTROLLER);
        ELITE_FABRICATOR_CONTROLLER_ITEM.setRegistryName(ELITE_FABRICATOR_CONTROLLER.getRegistryName());
        ELITE_FABRICATOR_HOUSING = new BlockFabricatorHousing("elite_fabricator_housing");
        ELITE_FABRICATOR_HOUSING_ITEM = new ItemBlock(ELITE_FABRICATOR_HOUSING);
        ELITE_FABRICATOR_HOUSING_ITEM.setRegistryName(ELITE_FABRICATOR_HOUSING.getRegistryName());

        // Upgrade Benches: tier 1 (light blue) and tier 3 (purple); tier 2 is
        // Techguns' own bench, renamed Advanced Upgrade Bench.
        UPGRADE_BENCH = new BlockTieredUpgradeBench("upgrade_bench", TileEntityBasicUpgradeBench::new,
                GuiHandler.UPGRADE_BENCH);
        UPGRADE_BENCH_ITEM = new ItemBlock(UPGRADE_BENCH);
        UPGRADE_BENCH_ITEM.setRegistryName(UPGRADE_BENCH.getRegistryName());
        ELITE_UPGRADE_BENCH = new BlockTieredUpgradeBench("elite_upgrade_bench", TileEntityEliteUpgradeBench::new,
                GuiHandler.ELITE_UPGRADE_BENCH);
        ELITE_UPGRADE_BENCH_ITEM = new ItemBlock(ELITE_UPGRADE_BENCH);
        ELITE_UPGRADE_BENCH_ITEM.setRegistryName(ELITE_UPGRADE_BENCH.getRegistryName());

        // Breaching charge for doors; works like Techguns' Mining Charge for now.
        DOOR_CHARGE = new com.TGaddon.techgunsexpanded.explosives.BlockDoorCharge();
        DOOR_CHARGE_ITEM = new ItemBlock(DOOR_CHARGE);
        DOOR_CHARGE_ITEM.setRegistryName(DOOR_CHARGE.getRegistryName());
}}