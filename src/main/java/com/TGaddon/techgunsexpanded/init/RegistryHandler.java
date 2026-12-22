package com.TGaddon.techgunsexpanded.init;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.player.FillBucketEvent;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryModifiable;

@Mod.EventBusSubscriber(modid = TechgunsExpanded.MODID)
public final class RegistryHandler {

    private RegistryHandler() {}

    @SubscribeEvent
    public static void onBlockRegister(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(ModFluids.OIL_BLOCK);
        event.getRegistry().register(ModBlocks.TUNGSTEN_CARBIDE_ORE);
        event.getRegistry().register(ModBlocks.TUNGSTEN_CARBIDE_BLOCK);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK2);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK3);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK4);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK5);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK6);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_CREATIVE);
        event.getRegistry().register(ModBlocks.ENRICHED_URANIUM_BLOCK);
        event.getRegistry().register(ModBlocks.CREATIVE_MECHANISM_BLOCK);
        event.getRegistry().register(ModBlocks.ADVANCED_METAL_PRESS);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_METAL_PRESS);
        event.getRegistry().register(ModBlocks.ELITE_METAL_PRESS);
        event.getRegistry().register(ModBlocks.ADVANCED_AMMO_PRESS);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_AMMO_PRESS);
        event.getRegistry().register(ModBlocks.ELITE_AMMO_PRESS);
        event.getRegistry().register(ModBlocks.ADVANCED_CHARGING_STATION);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_CHARGING_STATION);
        event.getRegistry().register(ModBlocks.ELITE_CHARGING_STATION);
        event.getRegistry().register(ModBlocks.ADVANCED_BLAST_FURNACE);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_BLAST_FURNACE);
        event.getRegistry().register(ModBlocks.ELITE_BLAST_FURNACE);
        event.getRegistry().register(ModBlocks.ADVANCED_GRINDER);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_GRINDER);
        event.getRegistry().register(ModBlocks.ELITE_GRINDER);
        event.getRegistry().register(ModBlocks.ADVANCED_FABRICATOR_CONTROLLER);
        event.getRegistry().register(ModBlocks.ADVANCED_FABRICATOR_HOUSING);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_FABRICATOR_CONTROLLER);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_FABRICATOR_HOUSING);
        event.getRegistry().register(ModBlocks.ELITE_FABRICATOR_CONTROLLER);
        event.getRegistry().register(ModBlocks.ELITE_FABRICATOR_HOUSING);
        event.getRegistry().register(ModBlocks.UPGRADE_BENCH);
        event.getRegistry().register(ModBlocks.ELITE_UPGRADE_BENCH);
        event.getRegistry().register(ModBlocks.DOOR_CHARGE);
    }

    /** Enchantments: the HUD Targeting System armor upgrade. */
    @SubscribeEvent
    public static void onEnchantmentRegister(RegistryEvent.Register<net.minecraft.enchantment.Enchantment> event) {
        event.getRegistry().register(com.TGaddon.techgunsexpanded.hud.HudTargeting.HUD_TARGETING);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.hud.PredictiveTargeting.PREDICTIVE_TARGETING);
    }

    @SubscribeEvent
    public static void onItemRegister(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(ModFluids.OIL_BUCKET);
        event.getRegistry().register(ModItems.TUNGSTEN_CARBIDE_INGOT);
        event.getRegistry().register(ModItems.DIAMOND_WIRE);
        event.getRegistry().register(ModItems.TITANIUM_SUPERWIRE);
        event.getRegistry().register(ModItems.COOLING_LIQUID_BOTTLE);
        event.getRegistry().register(ModItems.PLASMA_EMITTER);
        event.getRegistry().register(ModItems.RAILGUN_SNIPER_BARREL);
        event.getRegistry().register(ModItems.PLASMA_HARDENED_LASER_BARREL);
        event.getRegistry().register(ModItems.ANODA_SUPERWIRE);
        event.getRegistry().register(ModItems.ULTRATANIUM_INGOT);
        event.getRegistry().register(ModItems.THUMB_TUNGSTEN_ORE);
        event.getRegistry().register(ModItems.NETHER_ARMOR_PLATING);
        event.getRegistry().register(ModItems.ADVANCED_CYBERNETIC_PARTS);
        event.getRegistry().register(ModItems.POWER_ARMOR_PLATING_MK2);
        event.getRegistry().register(ModItems.ELITE_CYBERNETIC_PARTS);
        event.getRegistry().register(ModItems.MECHANICAL_PARTS_TITAN);
        event.getRegistry().register(ModItems.TUNGSTEN_CARBIDE_PLATE);
        event.getRegistry().register(ModItems.MECHANICAL_PARTS_TUNGSTEN_CARBIDE);
        event.getRegistry().register(ModItems.OVERHEATED_BLAZE_ROD);
        event.getRegistry().register(ModItems.CARBON_FIBER_WING);
        event.getRegistry().register(ModItems.ROCKET_FAIRING);
        event.getRegistry().register(ModItems.ROCKET_ENGINE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.rockets.ModRockets.AMMO_HP);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.rockets.ModRockets.AMMO_HP_HV);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.equipment.ModEquipment.ANTIGRAV_JETPACK);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.LASER_DRILL);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.weapons.ModWeapons.BLASTER_RIFLE_MK2);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.weapons.ModWeapons.RAILGUN_SNIPER_RIFLE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.weapons.ModWeapons.BARRICADE_PIERCING_AMMO);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.weapons.ModWeapons.HOMING_RAILGUN_AMMO);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.weapons.ModWeapons.ANTIMATTER_RAILGUN_BULLET);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.hud.HudTargeting.ITEM);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.hud.PredictiveTargeting.ITEM);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.SILK_TOUCH_UPGRADE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.MAGNET_UPGRADE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.AUTO_SMELTING_UPGRADE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.FLUID_CONVERTER_UPGRADE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.AREA_EXPANSION_UPGRADE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.ENERGY_EFFICIENCY_UPGRADE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.tools.ModTools.CAPACITY_UPGRADE);
        event.getRegistry().register(com.TGaddon.techgunsexpanded.ammo.BreachingAmmo.BREACHING_SHELLS);
        event.getRegistry().register(ModBlocks.TUNGSTEN_CARBIDE_ORE_ITEM);
        event.getRegistry().register(ModBlocks.TUNGSTEN_CARBIDE_BLOCK_ITEM);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_ITEM);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK2_ITEM);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK3_ITEM);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK4_ITEM);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK5_ITEM);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_MK6_ITEM);
        event.getRegistry().register(ModBlocks.FUEL_GENERATOR_CREATIVE_ITEM);
        event.getRegistry().register(ModBlocks.ENRICHED_URANIUM_BLOCK_ITEM);
        event.getRegistry().register(ModBlocks.CREATIVE_MECHANISM_BLOCK_ITEM);
        event.getRegistry().register(ModBlocks.ADVANCED_METAL_PRESS_ITEM);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_METAL_PRESS_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_METAL_PRESS_ITEM);
        event.getRegistry().register(ModBlocks.ADVANCED_AMMO_PRESS_ITEM);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_AMMO_PRESS_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_AMMO_PRESS_ITEM);
        event.getRegistry().register(ModBlocks.ADVANCED_CHARGING_STATION_ITEM);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_CHARGING_STATION_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_CHARGING_STATION_ITEM);
        event.getRegistry().register(ModBlocks.ADVANCED_BLAST_FURNACE_ITEM);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_BLAST_FURNACE_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_BLAST_FURNACE_ITEM);
        event.getRegistry().register(ModBlocks.ADVANCED_GRINDER_ITEM);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_GRINDER_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_GRINDER_ITEM);
        event.getRegistry().register(ModBlocks.ADVANCED_FABRICATOR_CONTROLLER_ITEM);
        event.getRegistry().register(ModBlocks.ADVANCED_FABRICATOR_HOUSING_ITEM);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_FABRICATOR_CONTROLLER_ITEM);
        event.getRegistry().register(ModBlocks.PROFESSIONAL_FABRICATOR_HOUSING_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_FABRICATOR_CONTROLLER_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_FABRICATOR_HOUSING_ITEM);
        event.getRegistry().register(ModBlocks.UPGRADE_BENCH_ITEM);
        event.getRegistry().register(ModBlocks.ELITE_UPGRADE_BENCH_ITEM);
        event.getRegistry().register(ModBlocks.DOOR_CHARGE_ITEM);
    }

    @SubscribeEvent
    public static void onRecipeRegister(RegistryEvent.Register<IRecipe> event) {
        Item itemShared = Item.REGISTRY.getObject(new ResourceLocation("techguns", "itemshared"));
        if (itemShared == null) return;

        // Rocket Fairing:
        //   [ - ]                 [Titanium Plate]  [ - ]
        //   [ - ]                 [Obsidian Steel]  [ - ]
        //   [Obsidian Steel]      [Titanium Plate]  [Obsidian Steel]
        // Obsidian Steel Plate = metadata 51, Titanium Plate = metadata 54
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "rocket_fairing"),
            null,
            new ItemStack(ModItems.ROCKET_FAIRING),
            " T ",
            " O ",
            "OTO",
            'T', new ItemStack(itemShared, 1, 54),
            'O', new ItemStack(itemShared, 1, 51)
        );

        // Rocket Engine:
        //   [Steel Plate]    [Fuel Tank (Empty)] [Steel Plate]
        //   [Obsidian Steel] [Pump Mechanism]    [Obsidian Steel]
        //   [Obsidian Steel] [ - ]               [Obsidian Steel]
        // Fuel Tank (Empty) = 28, Steel Plate = 50, Obsidian Steel Plate = 51,
        // Pump Mechanism = 72
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "rocket_engine"),
            null,
            new ItemStack(ModItems.ROCKET_ENGINE),
            "SFS",
            "OPO",
            "O O",
            'S', new ItemStack(itemShared, 1, 50),
            'F', new ItemStack(itemShared, 1, 28),
            'O', new ItemStack(itemShared, 1, 51),
            'P', new ItemStack(itemShared, 1, 72)
        );

        // Carbon Fiber Wing:
        //   [Titanium Ingot] [Titanium Ingot] [Titanium Ingot]
        //   [Carbon Plate]   [Carbon Plate]   [Carbon Plate]
        //   [Carbon Plate]   [Carbon Plate]   [Carbon Plate]
        // Carbon Plate = metadata 53, Titanium Ingot = metadata 85
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "carbon_fiber_wing"),
            null,
            new ItemStack(ModItems.CARBON_FIBER_WING),
            "TTT",
            "CCC",
            "CCC",
            'T', new ItemStack(itemShared, 1, 85),
            'C', new ItemStack(itemShared, 1, 53)
        );

        // Anti-Gravity Jetpack:
        //   [Carbon Plate]      [Elite Circuit Board] [Carbon Plate]
        //   [Carbon Fiber Wing] [Anti-Gravity Device] [Carbon Fiber Wing]
        //   [Carbon Plate]      [Elite Circuit Board] [Carbon Plate]
        // Carbon Plate = metadata 53, Elite Circuit Board = metadata 66.
        // The Anti-Gravity Device is damageable (its charge is stored as damage),
        // so it is matched with WILDCARD_VALUE - otherwise a pack that has been
        // flown even once would no longer fit the recipe.
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "antigrav_jetpack"),
            null,
            new ItemStack(com.TGaddon.techgunsexpanded.equipment.ModEquipment.ANTIGRAV_JETPACK),
            "CEC",
            "WAW",
            "CEC",
            'C', new ItemStack(itemShared, 1, 53),
            'E', new ItemStack(itemShared, 1, 66),
            'W', new ItemStack(ModItems.CARBON_FIBER_WING),
            'A', new ItemStack(techguns.TGItems.ANTI_GRAV_PACK, 1,
                    net.minecraftforge.oredict.OreDictionary.WILDCARD_VALUE)
        );

        // High-Power Rocket:
        //   [ - ]         [Steel Plate]            [ - ]
        //   [Steel Plate] [Advanced Mining Charge] [Steel Plate]
        //   [Steel Plate] [TGX]                    [Steel Plate]
        // Steel Plate = itemshared 50, TGX = itemshared 75,
        // Advanced Mining Charge = block techguns:explosive_charge, metadata 1.
        Item explosiveCharge = Item.REGISTRY.getObject(new ResourceLocation("techguns", "explosive_charge"));
        if (explosiveCharge != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "rocket_high_power"),
                null,
                new ItemStack(com.TGaddon.techgunsexpanded.rockets.ModRockets.AMMO_HP),
                " S ",
                "SMS",
                "STS",
                'S', new ItemStack(itemShared, 1, 50),
                'M', new ItemStack(explosiveCharge, 1, 1),
                'T', new ItemStack(itemShared, 1, 75)
            );
        }

        // Copper Wire = metadata 62, Mechanical Parts (Iron) = metadata 57
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "fuel_generator"),
            null,
            new ItemStack(ModBlocks.FUEL_GENERATOR),
            "IWI",
            "MFM",
            "IWI",
            'I', Items.IRON_INGOT,
            'W', new ItemStack(itemShared, 1, 62),
            'M', new ItemStack(itemShared, 1, 57),
            'F', Blocks.FURNACE
        );

        // Steel Ingot = metadata 83, Copper Wire = metadata 62, Iron Plate = metadata 46
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "fuel_generator_mk2"),
            null,
            new ItemStack(ModBlocks.FUEL_GENERATOR_MK2),
            "SWS",
            "PGP",
            "SWS",
            'S', new ItemStack(itemShared, 1, 83),
            'W', new ItemStack(itemShared, 1, 62),
            'P', new ItemStack(itemShared, 1, 46),
            'G', new ItemStack(ModBlocks.FUEL_GENERATOR)
        );

        // Obsidian Steel Ingot = metadata 84, Gold Wire = metadata 63, Mechanical Parts (Hardened) = metadata 58
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "fuel_generator_mk3"),
            null,
            new ItemStack(ModBlocks.FUEL_GENERATOR_MK3),
            "OGO",
            "MFM",
            "OGO",
            'O', new ItemStack(itemShared, 1, 84),
            'G', new ItemStack(itemShared, 1, 63),
            'M', new ItemStack(itemShared, 1, 58),
            'F', new ItemStack(ModBlocks.FUEL_GENERATOR_MK2)
        );

        // Carbon Plate = metadata 53, Mechanical Parts (Carbon) = metadata 59
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "fuel_generator_mk4"),
            null,
            new ItemStack(ModBlocks.FUEL_GENERATOR_MK4),
            "CWC",
            "DFD",
            "CMC",
            'C', new ItemStack(itemShared, 1, 53),
            'W', ModItems.DIAMOND_WIRE,
            'D', Items.DIAMOND,
            'F', new ItemStack(ModBlocks.FUEL_GENERATOR_MK3),
            'M', new ItemStack(itemShared, 1, 59)
        );

        // Titanium Ingot = metadata 85, Elite Circuit Board = metadata 66
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "fuel_generator_mk5"),
            null,
            new ItemStack(ModBlocks.FUEL_GENERATOR_MK5),
            "TWT",
            "EGE",
            "TWT",
            'T', new ItemStack(itemShared, 1, 85),
            'W', ModItems.DIAMOND_WIRE,
            'E', new ItemStack(itemShared, 1, 66),
            'G', new ItemStack(ModBlocks.FUEL_GENERATOR_MK4)
        );

        // Tungsten Carbide Block: 9x Tungsten Carbide Ingot
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "tungsten_carbide_block"),
            null,
            new ItemStack(ModBlocks.TUNGSTEN_CARBIDE_BLOCK),
            "TTT",
            "TTT",
            "TTT",
            'T', ModItems.TUNGSTEN_CARBIDE_INGOT
        );

        // Anoda Technology Superwire: 8x Titanium Superwire + Plasma Generator (meta 131)
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "anoda_superwire"),
            null,
            new ItemStack(ModItems.ANODA_SUPERWIRE),
            "TTT",
            "TPT",
            "TTT",
            'T', ModItems.TITANIUM_SUPERWIRE,
            'P', new ItemStack(itemShared, 1, 131)
        );

        // Creative Generator: Fuel Generator Mk6 + Creative Mechanism Block + Plasma Generator (meta 131)
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "fuel_generator_creative"),
            null,
            new ItemStack(ModBlocks.FUEL_GENERATOR_CREATIVE),
            "FCF",
            "CPC",
            "FCF",
            'F', new ItemStack(ModBlocks.FUEL_GENERATOR_MK6),
            'C', new ItemStack(ModBlocks.CREATIVE_MECHANISM_BLOCK),
            'P', new ItemStack(itemShared, 1, 131)
        );

        // Creative Mechanism Block: Anoda Superwire + Anti Gravity Core (meta 92) + Ultratanium Ingot
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "creative_mechanism_block"),
            null,
            new ItemStack(ModBlocks.CREATIVE_MECHANISM_BLOCK),
            "AGA",
            "UUU",
            "AGA",
            'A', ModItems.ANODA_SUPERWIRE,
            'G', new ItemStack(itemShared, 1, 92),
            'U', ModItems.ULTRATANIUM_INGOT
        );

        // Enriched Uranium Block: 9x Enriched Uranium (meta 98)
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "enriched_uranium_block"),
            null,
            new ItemStack(ModBlocks.ENRICHED_URANIUM_BLOCK),
            "EEE",
            "EEE",
            "EEE",
            'E', new ItemStack(itemShared, 1, 98)
        );

        // Titanium Superwire: Diamond Wire + Cooling Liquid Bottle + Titanium Ingot (meta 85)
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "titanium_superwire"),
            null,
            new ItemStack(ModItems.TITANIUM_SUPERWIRE),
            "DCD",
            "TTT",
            "DCD",
            'D', ModItems.DIAMOND_WIRE,
            'C', ModItems.COOLING_LIQUID_BOTTLE,
            'T', new ItemStack(itemShared, 1, 85)
        );

        // Furnace: Thumb Tungsten Ore -> Tungsten Carbide Ingot
        GameRegistry.addSmelting(
            ModItems.THUMB_TUNGSTEN_ORE,
            new ItemStack(ModItems.TUNGSTEN_CARBIDE_INGOT),
            1.0f
        );

        // Titanium Plate = metadata 54
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "fuel_generator_mk6"),
            null,
            new ItemStack(ModBlocks.FUEL_GENERATOR_MK6),
            "TST",
            "PGP",
            "TST",
            'T', ModItems.TUNGSTEN_CARBIDE_INGOT,
            'S', ModItems.TITANIUM_SUPERWIRE,
            'P', new ItemStack(itemShared, 1, 54),
            'G', new ItemStack(ModBlocks.FUEL_GENERATOR_MK5)
        );

        // The Infiltrator: upgrade an M4 Assault Rifle into the silenced variant.
        //   [Steel Plate 50] [Glass Pane]     [Steel Plate 50]
        //   [Redstone]       [M4 Assault Rifle][Plastic Gun Stock 43]
        //   [Redstone]       [Mech. Parts Hardened 58] [ - ]
        Item m4            = Item.REGISTRY.getObject(new ResourceLocation("techguns", "m4"));
        Item m4Infiltrator = Item.REGISTRY.getObject(new ResourceLocation("techguns", "m4_infiltrator"));
        if (m4 != null && m4Infiltrator != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "m4_infiltrator"),
                null,
                new ItemStack(m4Infiltrator),
                "SGS",
                "RMP",
                "RH ",
                'S', new ItemStack(itemShared, 1, 50),  // Steel Plate
                'G', new ItemStack(Blocks.GLASS_PANE),  // Glass Pane
                'R', new ItemStack(Items.REDSTONE),     // Redstone
                'M', new ItemStack(m4),                 // M4 Assault Rifle
                'P', new ItemStack(itemShared, 1, 43),  // Plastic Gun Stock
                'H', new ItemStack(itemShared, 1, 58)   // Mechanical Parts (Hardened)
            );
        }

        // Nether Combat Boots (techguns t4 praetor boots):
        //   [ - ]                 [Diamond Wire]        [ - ]
        //   [Adv. Cybernetic Parts][ - ]                [Adv. Cybernetic Parts]
        //   [Nether Armor Plating][ - ]                 [Nether Armor Plating]
        Item netherCombatBoots = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_praetor_boots"));
        if (netherCombatBoots != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "nether_combat_boots"),
                null,
                new ItemStack(netherCombatBoots),
                " W ",
                "C C",
                "P P",
                'W', ModItems.DIAMOND_WIRE,               // Diamond Wire
                'C', ModItems.ADVANCED_CYBERNETIC_PARTS,  // Advanced Cybernetic Parts
                'P', ModItems.NETHER_ARMOR_PLATING        // Nether Armor Plating
            );
        }

        // Nether Combat Chestplate (techguns t4 praetor chestplate):
        //   [Nether Armor Plating] [ - ]          [Nether Armor Plating]
        //   [Adv. Cybernetic Parts][Diamond Wire] [Adv. Cybernetic Parts]
        //   [Nether Armor Plating] [Nether Armor Plating][Nether Armor Plating]
        Item netherCombatChestplate = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_praetor_chestplate"));
        if (netherCombatChestplate != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "nether_combat_chestplate"),
                null,
                new ItemStack(netherCombatChestplate),
                "P P",
                "CWC",
                "PPP",
                'P', ModItems.NETHER_ARMOR_PLATING,       // Nether Armor Plating
                'C', ModItems.ADVANCED_CYBERNETIC_PARTS,  // Advanced Cybernetic Parts
                'W', ModItems.DIAMOND_WIRE                // Diamond Wire
            );
        }

        // Nether Combat Leggings (techguns t4 praetor leggings):
        //   [Nether Armor Plating] [Diamond Wire] [Nether Armor Plating]
        //   [Adv. Cybernetic Parts][ - ]          [Adv. Cybernetic Parts]
        //   [Nether Armor Plating] [ - ]          [Nether Armor Plating]
        Item netherCombatLeggings = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_praetor_leggings"));
        if (netherCombatLeggings != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "nether_combat_leggings"),
                null,
                new ItemStack(netherCombatLeggings),
                "PWP",
                "C C",
                "P P",
                'P', ModItems.NETHER_ARMOR_PLATING,       // Nether Armor Plating
                'C', ModItems.ADVANCED_CYBERNETIC_PARTS,  // Advanced Cybernetic Parts
                'W', ModItems.DIAMOND_WIRE                // Diamond Wire
            );
        }

        // Nether Combat Helmet (techguns t4 praetor helmet):
        //   [Adv. Cybernetic Parts][Nether Armor Plating][Adv. Cybernetic Parts]
        //   [Nether Armor Plating] [Tactical Mask]       [Nether Armor Plating]
        //   [ - ]                  [Diamond Wire]        [ - ]
        Item tacticalMask       = Item.REGISTRY.getObject(new ResourceLocation("techguns", "tacticalmask"));
        Item netherCombatHelmet = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_praetor_helmet"));
        if (tacticalMask != null && netherCombatHelmet != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "nether_combat_helmet"),
                null,
                new ItemStack(netherCombatHelmet),
                "CPC",
                "PMP",
                " W ",
                'C', ModItems.ADVANCED_CYBERNETIC_PARTS,  // Advanced Cybernetic Parts
                'P', ModItems.NETHER_ARMOR_PLATING,       // Nether Armor Plating
                'M', new ItemStack(tacticalMask),         // Tactical Mask
                'W', ModItems.DIAMOND_WIRE                // Diamond Wire
            );
        }

        // Advanced Cybernetic Parts:
        //   [Cybernetic Parts] [Diamond Wire]     [ - ]
        //   [Titanium Ingot]   [Cybernetic Parts] [ - ]
        //   [ - ]              [ - ]              [ - ]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "advanced_cybernetic_parts"),
            null,
            new ItemStack(ModItems.ADVANCED_CYBERNETIC_PARTS),
            "CW",
            "TC",
            'C', new ItemStack(itemShared, 1, 69),  // Cybernetic Parts
            'W', ModItems.DIAMOND_WIRE,             // Diamond Wire
            'T', new ItemStack(itemShared, 1, 85)   // Titanium Ingot
        );

        // Power Armor Mk2 Boots (techguns t4 power boots):
        //   [ - ]                    [Titanium Superwire]     [ - ]
        //   [Elite Cybernetic Parts] [ - ]                    [Elite Cybernetic Parts]
        //   [Power Armor Plating Mk2][ - ]                    [Power Armor Plating Mk2]
        Item powerBootsMk2 = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_power_boots"));
        if (powerBootsMk2 != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "power_armor_mk2_boots"),
                null,
                new ItemStack(powerBootsMk2),
                " W ",
                "C C",
                "P P",
                'W', ModItems.TITANIUM_SUPERWIRE,        // Titanium Superwire
                'C', ModItems.ELITE_CYBERNETIC_PARTS,    // Elite Cybernetic Parts
                'P', ModItems.POWER_ARMOR_PLATING_MK2    // Power Armor Plating Mk2
            );
        }

        // Power Armor Mk2 Leggings (techguns t4 power leggings):
        //   [Power Armor Plating Mk2][Titanium Superwire]     [Power Armor Plating Mk2]
        //   [Elite Cybernetic Parts] [ - ]                    [Elite Cybernetic Parts]
        //   [Power Armor Plating Mk2][ - ]                    [Power Armor Plating Mk2]
        Item powerLeggingsMk2 = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_power_leggings"));
        if (powerLeggingsMk2 != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "power_armor_mk2_leggings"),
                null,
                new ItemStack(powerLeggingsMk2),
                "PWP",
                "C C",
                "P P",
                'P', ModItems.POWER_ARMOR_PLATING_MK2,   // Power Armor Plating Mk2
                'W', ModItems.TITANIUM_SUPERWIRE,        // Titanium Superwire
                'C', ModItems.ELITE_CYBERNETIC_PARTS     // Elite Cybernetic Parts
            );
        }

        // Power Armor Mk2 Chestplate (techguns t4 power chestplate):
        //   [Power Armor Plating Mk2][ - ]                       [Power Armor Plating Mk2]
        //   [Elite Cybernetic Parts] [Anoda Technology Superwire][Elite Cybernetic Parts]
        //   [Power Armor Plating Mk2][Power Armor Plating Mk2]   [Power Armor Plating Mk2]
        Item powerChestplateMk2 = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_power_chestplate"));
        if (powerChestplateMk2 != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "power_armor_mk2_chestplate"),
                null,
                new ItemStack(powerChestplateMk2),
                "P P",
                "CAC",
                "PPP",
                'P', ModItems.POWER_ARMOR_PLATING_MK2,   // Power Armor Plating Mk2
                'C', ModItems.ELITE_CYBERNETIC_PARTS,    // Elite Cybernetic Parts
                'A', ModItems.ANODA_SUPERWIRE            // Anoda Technology Superwire
            );
        }

        // Power Armor Mk2 Helmet (techguns t4 power helmet):
        //   [Elite Cybernetic Parts] [Power Armor Plating Mk2][Elite Cybernetic Parts]
        //   [Power Armor Plating Mk2][Tactical Mask]          [Power Armor Plating Mk2]
        //   [ - ]                    [Titanium Superwire]     [ - ]
        Item tacticalMaskPh    = Item.REGISTRY.getObject(new ResourceLocation("techguns", "tacticalmask"));
        Item powerHelmetMk2    = Item.REGISTRY.getObject(new ResourceLocation("techguns", "t4_power_helmet"));
        if (tacticalMaskPh != null && powerHelmetMk2 != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "power_armor_mk2_helmet"),
                null,
                new ItemStack(powerHelmetMk2),
                "CPC",
                "PMP",
                " W ",
                'C', ModItems.ELITE_CYBERNETIC_PARTS,    // Elite Cybernetic Parts
                'P', ModItems.POWER_ARMOR_PLATING_MK2,   // Power Armor Plating Mk2
                'M', new ItemStack(tacticalMaskPh),      // Tactical Mask
                'W', ModItems.TITANIUM_SUPERWIRE         // Titanium Superwire
            );
        }

        // Alien Blaster (techguns alienblaster):
        //   [Laser Barrel]       [Mechanical Parts (Carbon)][Titanium Plate]
        //   [ - ]                [Carbon Receiver]          [Diamond Wire]
        //   [ - ]                [ - ]                      [Energy Cell]
        Item alienBlaster = Item.REGISTRY.getObject(new ResourceLocation("techguns", "alienblaster"));
        if (alienBlaster != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "alien_blaster"),
                null,
                new ItemStack(alienBlaster),
                "BMT",
                " RW",
                "  E",
                'B', new ItemStack(itemShared, 1, 41),  // Laser Barrel
                'M', new ItemStack(itemShared, 1, 59),  // Mechanical Parts (Carbon)
                'T', new ItemStack(itemShared, 1, 54),  // Titanium Plate
                'R', new ItemStack(itemShared, 1, 36),  // Carbon Receiver
                'W', ModItems.DIAMOND_WIRE,             // Diamond Wire
                'E', new ItemStack(itemShared, 1, 29)   // Energy Cell
            );
        }

        // Power Hammer (techguns powerhammer):
        //   [Steel Plate]  [ - ]                 [ - ]
        //   [Steel Plate]  [Steel Receiver]      [Plastic Gun Stock]
        //   [Steel Plate]  [Compressed Air Tank] [Mechanical Parts (Iron)]
        Item powerHammer = Item.REGISTRY.getObject(new ResourceLocation("techguns", "powerhammer"));
        if (powerHammer != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "power_hammer"),
                null,
                new ItemStack(powerHammer),
                "P  ",
                "PRG",
                "PAM",
                'P', new ItemStack(itemShared, 1, 50),  // Steel Plate
                'R', new ItemStack(itemShared, 1, 34),  // Steel Receiver
                'G', new ItemStack(itemShared, 1, 43),  // Plastic Gun Stock
                'A', new ItemStack(itemShared, 1, 23),  // Compressed Air Tank
                'M', new ItemStack(itemShared, 1, 57)   // Mechanical Parts (Iron)
            );
        }

        // ---- Multi-line machines (v1.3) ----
        // Techguns' machine blocks: techguns:basicmachine (Ammo Press = meta 0,
        // Metal Press = meta 1).
        Item basicMachine = Item.REGISTRY.getObject(new ResourceLocation("techguns", "basicmachine"));

        // Advanced Ammo Press:
        //   [Steel Ingot]  [Lead Ingot]              [Steel Ingot]
        //   [Bronze Ingot] [Ammo Press]              [Bronze Ingot]
        //   [Steel Ingot]  [Mechanical Parts (Iron)] [Steel Ingot]
        if (basicMachine != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "advanced_ammo_press"),
                null,
                new ItemStack(ModBlocks.ADVANCED_AMMO_PRESS_ITEM),
                "SLS",
                "BAB",
                "SMS",
                'S', new ItemStack(itemShared, 1, 83),   // Steel Ingot
                'L', new ItemStack(itemShared, 1, 82),   // Lead Ingot
                'B', new ItemStack(itemShared, 1, 81),   // Bronze Ingot
                'A', new ItemStack(basicMachine, 1, 0),  // Ammo Press
                'M', new ItemStack(itemShared, 1, 57)    // Mechanical Parts (Iron)
            );

            // Professional Ammo Press:
            //   [Obsidian Steel Ingot] [Steel Ingot]                  [Obsidian Steel Ingot]
            //   [Bronze Ingot]         [Advanced Ammo Press]          [Bronze Ingot]
            //   [Obsidian Steel Ingot] [Mechanical Parts (Hardened)]  [Obsidian Steel Ingot]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "professional_ammo_press"),
                null,
                new ItemStack(ModBlocks.PROFESSIONAL_AMMO_PRESS_ITEM),
                "OSO",
                "BAB",
                "OMO",
                'O', new ItemStack(itemShared, 1, 84),   // Obsidian Steel Ingot
                'S', new ItemStack(itemShared, 1, 83),   // Steel Ingot
                'B', new ItemStack(itemShared, 1, 81),   // Bronze Ingot
                'A', new ItemStack(ModBlocks.ADVANCED_AMMO_PRESS_ITEM),  // Advanced Ammo Press
                'M', new ItemStack(itemShared, 1, 58)    // Mechanical Parts (Hardened)
            );

            // Elite Ammo Press:
            //   [Carbon Plate]  [Obsidian Steel Ingot]       [Carbon Plate]
            //   [Bronze Ingot]  [Professional Ammo Press]    [Bronze Ingot]
            //   [Carbon Plate]  [Mechanical Parts (Carbon)]  [Carbon Plate]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "elite_ammo_press"),
                null,
                new ItemStack(ModBlocks.ELITE_AMMO_PRESS_ITEM),
                "COC",
                "BAB",
                "CMC",
                'C', new ItemStack(itemShared, 1, 53),   // Carbon Plate
                'O', new ItemStack(itemShared, 1, 84),   // Obsidian Steel Ingot
                'B', new ItemStack(itemShared, 1, 81),   // Bronze Ingot
                'A', new ItemStack(ModBlocks.PROFESSIONAL_AMMO_PRESS_ITEM),  // Professional Ammo Press
                'M', new ItemStack(itemShared, 1, 59)    // Mechanical Parts (Carbon)
            );

            // Advanced Metal Press:
            //   [Steel Ingot]  [Steel Plate]              [Steel Ingot]
            //   [Steel Ingot]  [Metal Press]              [Steel Ingot]
            //   [Steel Ingot]  [Mechanical Parts (Iron)]  [Steel Ingot]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "advanced_metal_press"),
                null,
                new ItemStack(ModBlocks.ADVANCED_METAL_PRESS_ITEM),
                "SPS",
                "SAS",
                "SMS",
                'S', new ItemStack(itemShared, 1, 83),   // Steel Ingot
                'P', new ItemStack(itemShared, 1, 50),   // Steel Plate
                'A', new ItemStack(basicMachine, 1, 1),  // Metal Press
                'M', new ItemStack(itemShared, 1, 57)    // Mechanical Parts (Iron)
            );

            // Professional Metal Press:
            //   [Obsidian Steel Ingot] [Obsidian Steel Plate]         [Obsidian Steel Ingot]
            //   [Obsidian Steel Ingot] [Advanced Metal Press]         [Obsidian Steel Ingot]
            //   [Obsidian Steel Ingot] [Mechanical Parts (Hardened)]  [Obsidian Steel Ingot]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "professional_metal_press"),
                null,
                new ItemStack(ModBlocks.PROFESSIONAL_METAL_PRESS_ITEM),
                "OPO",
                "OAO",
                "OMO",
                'O', new ItemStack(itemShared, 1, 84),   // Obsidian Steel Ingot
                'P', new ItemStack(itemShared, 1, 51),   // Obsidian Steel Plate
                'A', new ItemStack(ModBlocks.ADVANCED_METAL_PRESS_ITEM),  // Advanced Metal Press
                'M', new ItemStack(itemShared, 1, 58)    // Mechanical Parts (Hardened)
            );

            // Elite Metal Press:
            //   [Carbon Plate] [Obsidian Steel Plate]       [Carbon Plate]
            //   [Carbon Plate] [Professional Metal Press]   [Carbon Plate]
            //   [Carbon Plate] [Mechanical Parts (Carbon)]  [Carbon Plate]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "elite_metal_press"),
                null,
                new ItemStack(ModBlocks.ELITE_METAL_PRESS_ITEM),
                "CPC",
                "CAC",
                "CMC",
                'C', new ItemStack(itemShared, 1, 53),   // Carbon Plate
                'P', new ItemStack(itemShared, 1, 51),   // Obsidian Steel Plate
                'A', new ItemStack(ModBlocks.PROFESSIONAL_METAL_PRESS_ITEM),  // Professional Metal Press
                'M', new ItemStack(itemShared, 1, 59)    // Mechanical Parts (Carbon)
            );
        }

        // Techguns' simple machines: techguns:simplemachine. The item's meta
        // is the block's default state (facing north, << 2) with the machine
        // type: Charging Station = 10, Blast Furnace = 11.
        Item simpleMachine = Item.REGISTRY.getObject(new ResourceLocation("techguns", "simplemachine"));

        if (simpleMachine != null) {
            // Advanced Charging Station:
            //   [Gold Wire]        [Steel Plate] [Gold Wire]
            //   [Charging Station] [Coil]        [Charging Station]
            //   [Gold Wire]        [Steel Plate] [Gold Wire]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "advanced_charging_station"),
                null,
                new ItemStack(ModBlocks.ADVANCED_CHARGING_STATION_ITEM),
                "GPG",
                "CKC",
                "GPG",
                'G', new ItemStack(itemShared, 1, 63),     // Gold Wire
                'P', new ItemStack(itemShared, 1, 50),     // Steel Plate
                'C', new ItemStack(simpleMachine, 1, 10),  // Charging Station
                'K', new ItemStack(itemShared, 1, 68)      // Coil
            );

            // Professional Charging Station:
            //   [Gold Wire]                 [Obsidian Steel Plate] [Gold Wire]
            //   [Advanced Charging Station] [Cybernetic Parts]     [Advanced Charging Station]
            //   [Gold Wire]                 [Obsidian Steel Plate] [Gold Wire]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "professional_charging_station"),
                null,
                new ItemStack(ModBlocks.PROFESSIONAL_CHARGING_STATION_ITEM),
                "GPG",
                "CKC",
                "GPG",
                'G', new ItemStack(itemShared, 1, 63),     // Gold Wire
                'P', new ItemStack(itemShared, 1, 51),     // Obsidian Steel Plate
                'C', new ItemStack(ModBlocks.ADVANCED_CHARGING_STATION_ITEM),  // Advanced Charging Station
                'K', new ItemStack(itemShared, 1, 69)      // Cybernetic Parts
            );

            // Elite Charging Station:
            //   [Diamond Wire]                  [Carbon Plate]              [Diamond Wire]
            //   [Professional Charging Station] [Advanced Cybernetic Parts] [Professional Charging Station]
            //   [Diamond Wire]                  [Carbon Plate]              [Diamond Wire]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "elite_charging_station"),
                null,
                new ItemStack(ModBlocks.ELITE_CHARGING_STATION_ITEM),
                "WPW",
                "CKC",
                "WPW",
                'W', new ItemStack(ModItems.DIAMOND_WIRE),               // Diamond Wire
                'P', new ItemStack(itemShared, 1, 53),                   // Carbon Plate
                'C', new ItemStack(ModBlocks.PROFESSIONAL_CHARGING_STATION_ITEM),  // Professional Charging Station
                'K', new ItemStack(ModItems.ADVANCED_CYBERNETIC_PARTS)   // Advanced Cybernetic Parts
            );
        }

        // Reinforced Concrete: techguns:concrete, meta 0.
        Item concrete = Item.REGISTRY.getObject(new ResourceLocation("techguns", "concrete"));

        if (simpleMachine != null && concrete != null) {
            // Advanced Blast Furnace:
            //   [Steel Plate]         [Mechanical Parts (Iron)] [Steel Plate]
            //   [Steel Plate]         [Blast Furnace]           [Steel Plate]
            //   [Reinforced Concrete] [Block of Gold]           [Reinforced Concrete]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "advanced_blast_furnace"),
                null,
                new ItemStack(ModBlocks.ADVANCED_BLAST_FURNACE_ITEM),
                "PMP",
                "PFP",
                "RGR",
                'P', new ItemStack(itemShared, 1, 50),     // Steel Plate
                'M', new ItemStack(itemShared, 1, 57),     // Mechanical Parts (Iron)
                'F', new ItemStack(simpleMachine, 1, 11),  // Blast Furnace
                'R', new ItemStack(concrete, 1, 0),        // Reinforced Concrete
                'G', new ItemStack(net.minecraft.init.Blocks.GOLD_BLOCK)  // Block of Gold
            );
        }

        // Nether Metal (Plate): techguns:nethermetal, meta 0.
        Item netherMetal = Item.REGISTRY.getObject(new ResourceLocation("techguns", "nethermetal"));

        if (netherMetal != null) {
            // Professional Blast Furnace:
            //   [Obsidian Steel Plate] [Mechanical Parts (Hardened)] [Obsidian Steel Plate]
            //   [Obsidian Steel Plate] [Advanced Blast Furnace]       [Obsidian Steel Plate]
            //   [Nether Metal (Plate)] [Block of Gold]                [Nether Metal (Plate)]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "professional_blast_furnace"),
                null,
                new ItemStack(ModBlocks.PROFESSIONAL_BLAST_FURNACE_ITEM),
                "PMP",
                "PFP",
                "NGN",
                'P', new ItemStack(itemShared, 1, 51),     // Obsidian Steel Plate
                'M', new ItemStack(itemShared, 1, 58),     // Mechanical Parts (Hardened)
                'F', new ItemStack(ModBlocks.ADVANCED_BLAST_FURNACE_ITEM),  // Advanced Blast Furnace
                'N', new ItemStack(netherMetal, 1, 0),     // Nether Metal (Plate)
                'G', new ItemStack(net.minecraft.init.Blocks.GOLD_BLOCK)  // Block of Gold
            );
        }

        // Elite Blast Furnace:
        //   [Carbon Plate] [Mechanical Parts (Carbon)]   [Carbon Plate]
        //   [Carbon Plate] [Professional Blast Furnace]  [Carbon Plate]
        //   [Obsidian]     [Block of Diamond]            [Obsidian]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "elite_blast_furnace"),
            null,
            new ItemStack(ModBlocks.ELITE_BLAST_FURNACE_ITEM),
            "CMC",
            "CFC",
            "ODO",
            'C', new ItemStack(itemShared, 1, 53),     // Carbon Plate
            'M', new ItemStack(itemShared, 1, 59),     // Mechanical Parts (Carbon)
            'F', new ItemStack(ModBlocks.PROFESSIONAL_BLAST_FURNACE_ITEM),  // Professional Blast Furnace
            'O', new ItemStack(net.minecraft.init.Blocks.OBSIDIAN),       // Obsidian
            'D', new ItemStack(net.minecraft.init.Blocks.DIAMOND_BLOCK)   // Block of Diamond
        );

        // Techguns' Grinder: techguns:simplemachine2, item meta 8.
        Item simpleMachine2 = Item.REGISTRY.getObject(new ResourceLocation("techguns", "simplemachine2"));

        if (simpleMachine2 != null) {
            // Advanced Grinder:
            //   [Steel Plate]             [Mechanical Parts (Iron)] [Steel Plate]
            //   [Mechanical Parts (Iron)] [Grinder]                 [Mechanical Parts (Iron)]
            //   [Steel Plate]             [Copper Wire]             [Steel Plate]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "advanced_grinder"),
                null,
                new ItemStack(ModBlocks.ADVANCED_GRINDER_ITEM),
                "PMP",
                "MGM",
                "PWP",
                'P', new ItemStack(itemShared, 1, 50),     // Steel Plate
                'M', new ItemStack(itemShared, 1, 57),     // Mechanical Parts (Iron)
                'G', new ItemStack(simpleMachine2, 1, 8),  // Grinder
                'W', new ItemStack(itemShared, 1, 62)      // Copper Wire
            );
        }

        // Professional Grinder:
        //   [Obsidian Steel Plate]        [Mechanical Parts (Hardened)] [Obsidian Steel Plate]
        //   [Mechanical Parts (Hardened)] [Advanced Grinder]            [Mechanical Parts (Hardened)]
        //   [Obsidian Steel Plate]        [Gold Wire]                   [Obsidian Steel Plate]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "professional_grinder"),
            null,
            new ItemStack(ModBlocks.PROFESSIONAL_GRINDER_ITEM),
            "PMP",
            "MGM",
            "PWP",
            'P', new ItemStack(itemShared, 1, 51),     // Obsidian Steel Plate
            'M', new ItemStack(itemShared, 1, 58),     // Mechanical Parts (Hardened)
            'G', new ItemStack(ModBlocks.ADVANCED_GRINDER_ITEM),  // Advanced Grinder
            'W', new ItemStack(itemShared, 1, 63)      // Gold Wire
        );

        // Elite Grinder:
        //   [Carbon Plate]              [Mechanical Parts (Carbon)] [Carbon Plate]
        //   [Mechanical Parts (Carbon)] [Professional Grinder]      [Mechanical Parts (Carbon)]
        //   [Carbon Plate]              [Diamond Wire]              [Carbon Plate]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "elite_grinder"),
            null,
            new ItemStack(ModBlocks.ELITE_GRINDER_ITEM),
            "PMP",
            "MGM",
            "PWP",
            'P', new ItemStack(itemShared, 1, 53),     // Carbon Plate
            'M', new ItemStack(itemShared, 1, 59),     // Mechanical Parts (Carbon)
            'G', new ItemStack(ModBlocks.PROFESSIONAL_GRINDER_ITEM),  // Professional Grinder
            'W', new ItemStack(ModItems.DIAMOND_WIRE)  // Diamond Wire
        );

        // Techguns' multiblock parts: techguns:multiblockmachine (1 = Fabricator Glass).
        Item multiBlockMachine = Item.REGISTRY.getObject(new ResourceLocation("techguns", "multiblockmachine"));

        if (multiBlockMachine != null) {
            // Advanced Fabricator Controller:
            //   [Steel Plate]      [Fabricator Glass]            [Steel Plate]
            //   [Cybernetic Parts] [Advanced Fabricator Housing] [Cybernetic Parts]
            //   [Steel Plate]      [Fabricator Glass]            [Steel Plate]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "advanced_fabricator_controller"),
                null,
                new ItemStack(ModBlocks.ADVANCED_FABRICATOR_CONTROLLER_ITEM),
                "PGP",
                "CHC",
                "PGP",
                'P', new ItemStack(itemShared, 1, 50),         // Steel Plate
                'G', new ItemStack(multiBlockMachine, 1, 1),   // Fabricator Glass
                'C', new ItemStack(itemShared, 1, 69),         // Cybernetic Parts
                'H', new ItemStack(ModBlocks.ADVANCED_FABRICATOR_HOUSING_ITEM)  // Advanced Fabricator Housing
            );

            // Professional Fabricator Controller:
            //   [Obsidian Steel Plate]      [Fabricator Glass]                [Obsidian Steel Plate]
            //   [Advanced Cybernetic Parts] [Professional Fabricator Housing] [Advanced Cybernetic Parts]
            //   [Obsidian Steel Plate]      [Fabricator Glass]                [Obsidian Steel Plate]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "professional_fabricator_controller"),
                null,
                new ItemStack(ModBlocks.PROFESSIONAL_FABRICATOR_CONTROLLER_ITEM),
                "PGP",
                "AHA",
                "PGP",
                'P', new ItemStack(itemShared, 1, 51),         // Obsidian Steel Plate
                'G', new ItemStack(multiBlockMachine, 1, 1),   // Fabricator Glass
                'A', new ItemStack(ModItems.ADVANCED_CYBERNETIC_PARTS),  // Advanced Cybernetic Parts
                'H', new ItemStack(ModBlocks.PROFESSIONAL_FABRICATOR_HOUSING_ITEM)  // Professional Fabricator Housing
            );

            // Elite Fabricator Controller:
            //   [Carbon Plate]           [Fabricator Glass]         [Carbon Plate]
            //   [Elite Cybernetic Parts] [Elite Fabricator Housing] [Elite Cybernetic Parts]
            //   [Carbon Plate]           [Fabricator Glass]         [Carbon Plate]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "elite_fabricator_controller"),
                null,
                new ItemStack(ModBlocks.ELITE_FABRICATOR_CONTROLLER_ITEM),
                "PGP",
                "EHE",
                "PGP",
                'P', new ItemStack(itemShared, 1, 53),         // Carbon Plate
                'G', new ItemStack(multiBlockMachine, 1, 1),   // Fabricator Glass
                'E', new ItemStack(ModItems.ELITE_CYBERNETIC_PARTS),  // Elite Cybernetic Parts
                'H', new ItemStack(ModBlocks.ELITE_FABRICATOR_HOUSING_ITEM)  // Elite Fabricator Housing
            );

            // Advanced Fabricator Housing (from Techguns' Fabricator Housing, techguns:multiblockmachine 0):
            //   [Obsidian Steel Plate] [Mechanical Parts (Carbon)] [Obsidian Steel Plate]
            //   [Cybernetic Parts]     [Fabricator Housing]        [Cybernetic Parts]
            //   [Obsidian Steel Plate] [Elite Circuit Board]       [Obsidian Steel Plate]
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "advanced_fabricator_housing"),
                null,
                new ItemStack(ModBlocks.ADVANCED_FABRICATOR_HOUSING_ITEM),
                "PMP",
                "CHC",
                "PEP",
                'P', new ItemStack(itemShared, 1, 51),         // Obsidian Steel Plate
                'M', new ItemStack(itemShared, 1, 59),         // Mechanical Parts (Carbon)
                'C', new ItemStack(itemShared, 1, 69),         // Cybernetic Parts
                'H', new ItemStack(multiBlockMachine, 1, 0),   // Fabricator Housing
                'E', new ItemStack(itemShared, 1, 66)          // Elite Circuit Board
            );
        }

        // Professional Fabricator Housing:
        //   [Carbon Plate]              [Mechanical Parts (Titan)]    [Carbon Plate]
        //   [Advanced Cybernetic Parts] [Advanced Fabricator Housing] [Advanced Cybernetic Parts]
        //   [Carbon Plate]              [Cybernetic Parts]            [Carbon Plate]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "professional_fabricator_housing"),
            null,
            new ItemStack(ModBlocks.PROFESSIONAL_FABRICATOR_HOUSING_ITEM),
            "PMP",
            "AHA",
            "PCP",
            'P', new ItemStack(itemShared, 1, 53),         // Carbon Plate
            'M', new ItemStack(ModItems.MECHANICAL_PARTS_TITAN),        // Mechanical Parts (Titan)
            'A', new ItemStack(ModItems.ADVANCED_CYBERNETIC_PARTS),     // Advanced Cybernetic Parts
            'H', new ItemStack(ModBlocks.ADVANCED_FABRICATOR_HOUSING_ITEM),  // Advanced Fabricator Housing
            'C', new ItemStack(itemShared, 1, 69)          // Cybernetic Parts
        );

        // Elite Fabricator Housing:
        //   [Titanium Plate]         [Mechanical Parts (Tungsten Carbide)] [Titanium Plate]
        //   [Elite Cybernetic Parts] [Professional Fabricator Housing]     [Elite Cybernetic Parts]
        //   [Titanium Plate]         [Advanced Cybernetic Parts]           [Titanium Plate]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "elite_fabricator_housing"),
            null,
            new ItemStack(ModBlocks.ELITE_FABRICATOR_HOUSING_ITEM),
            "PMP",
            "EHE",
            "PAP",
            'P', new ItemStack(itemShared, 1, 54),         // Titanium Plate
            'M', new ItemStack(ModItems.MECHANICAL_PARTS_TUNGSTEN_CARBIDE),  // Mechanical Parts (Tungsten Carbide)
            'E', new ItemStack(ModItems.ELITE_CYBERNETIC_PARTS),        // Elite Cybernetic Parts
            'H', new ItemStack(ModBlocks.PROFESSIONAL_FABRICATOR_HOUSING_ITEM),  // Professional Fabricator Housing
            'A', new ItemStack(ModItems.ADVANCED_CYBERNETIC_PARTS)      // Advanced Cybernetic Parts
        );
    }

    /**
     * Replaces Techguns' default Vector crafting recipe with our own.
     *
     * Techguns ships two crafting recipes for the Vector (techguns:vector and
     * techguns:vector_alt). We remove both, then register our new one. Runs at
     * LOWEST priority so Techguns' recipes are already registered (and thus
     * removable) by the time this fires. The recipe registry is modifiable in
     * 1.12.2, which is what makes remove() possible.
     */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onRecipeOverride(RegistryEvent.Register<IRecipe> event) {
        Item itemShared = Item.REGISTRY.getObject(new ResourceLocation("techguns", "itemshared"));
        Item vector = Item.REGISTRY.getObject(new ResourceLocation("techguns", "vector"));
        if (itemShared == null || vector == null) {
            return;
        }

        IForgeRegistry<IRecipe> registry = event.getRegistry();
        if (registry instanceof IForgeRegistryModifiable) {
            IForgeRegistryModifiable<IRecipe> mod = (IForgeRegistryModifiable<IRecipe>) registry;
            mod.remove(new ResourceLocation("techguns", "vector"));
            mod.remove(new ResourceLocation("techguns", "vector_alt"));
            // Remove Techguns' default Power Hammer crafts (we keep our own, added
            // in onRecipeRegister). The head-upgrade recipes are left untouched.
            mod.remove(new ResourceLocation("techguns", "powerhammer"));
            mod.remove(new ResourceLocation("techguns", "powerhammer_alt"));
        }

        // New Vector recipe:
        //   [ - ]         [Glass Pane]     [Plastic Sheet]
        //   [Iron Barrel] [Iron Receiver]  [Plastic Gun Stock]
        //   [ - ]         [SMG Magazine]   [ - ]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "vector"),
            null,
            new ItemStack(vector),
            " GS",
            "IRP",
            " M ",
            'G', new ItemStack(Blocks.GLASS_PANE),   // Glass Pane
            'S', new ItemStack(itemShared, 1, 55),   // Plastic Sheet
            'I', new ItemStack(itemShared, 1, 38),   // Iron Barrel
            'R', new ItemStack(itemShared, 1, 33),   // Iron Receiver
            'P', new ItemStack(itemShared, 1, 43),   // Plastic Gun Stock
            'M', new ItemStack(itemShared, 1, 9)     // SMG Magazine
        );

        // ===== v1.4 =====

        // Plasma Emitter (#4387)
        //   [Titanium Plate] [Elite Circuit Board]                [Titanium Plate]
        //   [Carbon Plate]   [Reaction Chamber Heatray Focus]     [Carbon Plate]
        //   [Titanium Plate] [Titanium Superwire]                 [Titanium Plate]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "plasma_emitter"),
            null,
            new ItemStack(ModItems.PLASMA_EMITTER),
            "TET",
            "CHC",
            "TWT",
            'T', new ItemStack(itemShared, 1, 54),   // Titanium Plate
            'E', new ItemStack(itemShared, 1, 66),   // Elite Circuit Board
            'C', new ItemStack(itemShared, 1, 53),   // Carbon Plate
            'H', new ItemStack(itemShared, 1, 104),  // Reaction Chamber Heatray Focus
            'W', ModItems.TITANIUM_SUPERWIRE         // Titanium Superwire
        );

        // HUD Targeting System (#4385)
        //   [Carbon Plate]        [Advanced Cybernetic Parts] [Carbon Plate]
        //   [Elite Circuit Board] [Tactical Mask]             [Elite Circuit Board]
        //   [Carbon Plate]        [Elite Circuit Board]       [Carbon Plate]
        // Tactical Mask: any charge (it is used up like durability).
        Item tacticalMask = Item.REGISTRY.getObject(new ResourceLocation("techguns", "tacticalmask"));
        if (tacticalMask != null) {
            GameRegistry.addShapedRecipe(
                new ResourceLocation(TechgunsExpanded.MODID, "hud_targeting_system"),
                null,
                new ItemStack(com.TGaddon.techgunsexpanded.hud.HudTargeting.ITEM),
                "CAC",
                "EME",
                "CEC",
                'C', new ItemStack(itemShared, 1, 53),   // Carbon Plate
                'A', ModItems.ADVANCED_CYBERNETIC_PARTS, // Advanced Cybernetic Parts
                'E', new ItemStack(itemShared, 1, 66),   // Elite Circuit Board
                'M', new ItemStack(tacticalMask, 1, net.minecraftforge.oredict.OreDictionary.WILDCARD_VALUE) // Tactical Mask
            );
        }

        // Railgun Sniper Rifle (#4384) - loaded, as Techguns' Gauss Rifle recipe with slugs + Energy Cell
        //   [Diamond Block]         [Tungsten Carbide Plate] [Advanced Cybernetic Parts]
        //   [Railgun Sniper Barrel] [Railgun Sniper Barrel]  [Titanium Receiver]
        //   [Gauss Rifle Slugs]     [Energy Cell]            [Carbon Gun Stock]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "railgun_sniper_rifle"),
            null,
            new ItemStack(com.TGaddon.techgunsexpanded.weapons.ModWeapons.RAILGUN_SNIPER_RIFLE),
            "DTA",
            "BBR",
            "SEK",
            'D', new ItemStack(Blocks.DIAMOND_BLOCK),          // Diamond Block
            'T', ModItems.TUNGSTEN_CARBIDE_PLATE,              // Tungsten Carbide Plate
            'A', ModItems.ADVANCED_CYBERNETIC_PARTS,           // Advanced Cybernetic Parts
            'B', ModItems.RAILGUN_SNIPER_BARREL,               // Railgun Sniper Barrel
            'R', new ItemStack(itemShared, 1, 130),            // Titanium Receiver
            'S', new ItemStack(itemShared, 1, 127),            // Gauss Rifle Slugs
            'E', new ItemStack(itemShared, 1, 29),             // Energy Cell
            'K', new ItemStack(itemShared, 1, 44)              // Carbon Gun Stock
        );

        // Blaster Rifle MK2 - loaded (Energy Cell); any Blaster Rifle accepted, charged or empty
        //   [ ]                            [Tungsten Carbide Plate] [Advanced Cybernetic Parts]
        //   [Plasma Hardened Laser Barrel] [Titanium Receiver]      [Carbon Gun Stock]
        //   [ ]                            [Blaster Rifle]          [Energy Cell]
        GameRegistry.addShapedRecipe(
            new ResourceLocation(TechgunsExpanded.MODID, "blaster_rifle_mk2"),
            null,
            new ItemStack(com.TGaddon.techgunsexpanded.weapons.ModWeapons.BLASTER_RIFLE_MK2),
            " TA",
            "LRK",
            " GE",
            'T', ModItems.TUNGSTEN_CARBIDE_PLATE,              // Tungsten Carbide Plate
            'A', ModItems.ADVANCED_CYBERNETIC_PARTS,           // Advanced Cybernetic Parts
            'L', ModItems.PLASMA_HARDENED_LASER_BARREL,        // Plasma Hardened Laser Barrel
            'R', new ItemStack(itemShared, 1, 130),            // Titanium Receiver
            'K', new ItemStack(itemShared, 1, 44),             // Carbon Gun Stock
            'G', new ItemStack(techguns.TGuns.blasterrifle, 1, net.minecraftforge.oredict.OreDictionary.WILDCARD_VALUE), // Blaster Rifle
            'E', new ItemStack(itemShared, 1, 29)              // Energy Cell
        );
    }

    // 30000 тиков = 150 предметов за ведро (~2.3 стака), лава = 20000 тиков (~1.56 стака)
    /** Diagnostic: logs every rocket projectile spawn with its class + damage. */
    @SubscribeEvent
    public static void onRocketSpawn(net.minecraftforge.event.entity.EntityJoinWorldEvent event) {
        net.minecraft.entity.Entity ent = event.getEntity();
        if (ent instanceof techguns.entities.projectiles.RocketProjectile) {
            String dmg = "?";
            try {
                java.lang.reflect.Field f =
                        techguns.entities.projectiles.GenericProjectile.class.getDeclaredField("damage");
                f.setAccessible(true);
                dmg = String.valueOf(f.getFloat(ent));
            } catch (Exception ignored) {}
            System.out.println("[TechgunsExpanded][rockets] ROCKET SPAWNED class="
                    + ent.getClass().getName() + " damage=" + dmg
                    + " side=" + (ent.world != null && ent.world.isRemote ? "client" : "server"));
        }
    }

    /** Burn time of a bucket of oil (furnace, Fuel Generator). */
    private static final int OIL_BUCKET_BURN_TIME = 30000;

    /**
     * A bucket of oil burns: ours, and a bucket of any other oil Techguns
     * knows (Galacticraft's "oil" etc.) the same, unless its mod already gave
     * it a burn time. Only a full bucket (1000 mB) that leaves its empty
     * container behind - never a tank item, which would burn away whole.
     */
    @SubscribeEvent
    public static void onFurnaceFuel(FurnaceFuelBurnTimeEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.getItem() == ModFluids.OIL_BUCKET) {
            event.setBurnTime(OIL_BUCKET_BURN_TIME);
            return;
        }
        if (event.getBurnTime() > 0 || stack.isEmpty()
                || stack.getItem().getContainerItem(stack).isEmpty()) {
            return;
        }
        net.minecraftforge.fluids.FluidStack fluid = net.minecraftforge.fluids.FluidUtil.getFluidContained(stack);
        if (fluid != null && fluid.amount == net.minecraftforge.fluids.Fluid.BUCKET_VOLUME
                && techguns.TGFluids.oils.contains(fluid.getFluid())) {
            event.setBurnTime(OIL_BUCKET_BURN_TIME);
        }
    }

    /**
     * Lets an empty vanilla bucket scoop up a placed Oil source block.
     *
     * The custom OIL_BUCKET can place oil, but a plain empty bucket knows
     * nothing about our fluid, so vanilla does nothing when you right-click
     * spilled oil. This handler fills the empty bucket from a full source
     * block and removes it, mirroring how water/lava pickup works.
     */
    @SubscribeEvent
    public static void onFillBucket(FillBucketEvent event) {
        if (event.getResult() != Event.Result.DEFAULT) {
            return; // someone already handled it
        }
        ItemStack empty = event.getEmptyBucket();
        if (empty == null || empty.getItem() != Items.BUCKET) {
            return; // only plain empty buckets
        }
        RayTraceResult target = event.getTarget();
        if (target == null || target.typeOfHit != RayTraceResult.Type.BLOCK) {
            return;
        }

        World world = event.getWorld();
        BlockPos pos = target.getBlockPos();
        IBlockState state = world.getBlockState(pos);
        if (state.getBlock() != ModFluids.OIL_BLOCK) {
            return;
        }
        // Only a full source block (level 0) can be picked up.
        if (state.getValue(BlockFluidBase.LEVEL) != 0) {
            return;
        }

        world.setBlockToAir(pos);
        event.setFilledBucket(new ItemStack(ModFluids.OIL_BUCKET));
        event.setResult(Event.Result.ALLOW);
    }
}