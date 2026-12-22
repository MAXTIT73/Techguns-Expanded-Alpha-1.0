package com.TGaddon.techgunsexpanded;

import com.TGaddon.techgunsexpanded.init.GuiHandler;
import com.TGaddon.techgunsexpanded.init.ModBlocks;
import com.TGaddon.techgunsexpanded.init.ModFluids;
import com.TGaddon.techgunsexpanded.init.ModItems;
import com.TGaddon.techgunsexpanded.init.TileEntityFuelGenerator;
import com.TGaddon.techgunsexpanded.init.TileEntityFuelGeneratorMk2;
import com.TGaddon.techgunsexpanded.init.TileEntityFuelGeneratorMk3;
import com.TGaddon.techgunsexpanded.init.TileEntityFuelGeneratorMk4;
import com.TGaddon.techgunsexpanded.init.TileEntityFuelGeneratorMk5;
import com.TGaddon.techgunsexpanded.init.TileEntityFuelGeneratorMk6;
import com.TGaddon.techgunsexpanded.init.TileEntityFuelGeneratorCreative;
import com.TGaddon.techgunsexpanded.init.TileEntityAdvancedMetalPress;
import com.TGaddon.techgunsexpanded.rockets.ModRockets;
import com.TGaddon.techgunsexpanded.world.WorldGenTungstenCarbideOre;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fluids.Fluid;
import techguns.tileentities.operation.BlastFurnaceRecipes;
import techguns.tileentities.operation.ChemLabRecipes;
import techguns.tileentities.operation.FabricatorRecipe;
import techguns.tileentities.operation.MetalPressRecipes;
import techguns.tileentities.operation.ReactionChamberRecipe;
import techguns.util.ItemStackOreDict;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import org.apache.logging.log4j.Logger;
import techguns.Techguns;
import techguns.TGFluids;
import techguns.TGOreClusters;
import techguns.blocks.EnumOreClusterType;
import techguns.items.guns.GenericGun;
import techguns.plugins.crafttweaker.EnumGunStat;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;

@Mod(
    modid = TechgunsExpanded.MODID,
    name = TechgunsExpanded.NAME,
    version = TechgunsExpanded.VERSION,
    // Techguns is a hard dependency: this mod calls its classes directly, so
    // Forge must load Techguns first and refuse to start (with a clear "missing
    // mod" screen) instead of crashing with NoClassDefFoundError if it's absent.
    dependencies = "required-after:techguns"
)
public class TechgunsExpanded
{
    public static final String MODID = "techguns_expanded";
    public static final String NAME = "Techguns Expanded";
    public static final String VERSION = "1.4";

    public static TechgunsExpanded instance;

    private static Logger logger;


    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        instance = this;
        logger = event.getModLog();

        // Load the JSON config for the shield-block spread penalty (see the
        // core-mod transformer + ShieldSpreadConfig). Creates the file with
        // defaults (0.0 = no penalty) on first run.
        com.TGaddon.techgunsexpanded.core.ShieldSpreadConfig.load(event.getModConfigurationDirectory());

        // Switching weapons clears the old weapon's cooldown / reload (see the class).
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(
                com.TGaddon.techgunsexpanded.combat.WeaponSwitchHandler.class);

        ModFluids.registerFluid();

        // Register our oil so Techguns treats it as a valid oil AND fuel in its
        // recipes (e.g. filling fuel tanks) — the same list other mods' oils go
        // into. Must run in preInit, before Techguns builds those recipes during
        // the recipe registry event. Techguns only reads these lists, never
        // clears them, so appending is safe.
        if (!TGFluids.oils.contains(ModFluids.OIL))  TGFluids.oils.add(ModFluids.OIL);
        if (!TGFluids.fuels.contains(ModFluids.OIL)) TGFluids.fuels.add(ModFluids.OIL);

        ModItems.register();
        ModBlocks.register();
        ModRockets.createItems();
        com.TGaddon.techgunsexpanded.equipment.ModEquipment.createItems();
        com.TGaddon.techgunsexpanded.tools.ModTools.createItems();
        com.TGaddon.techgunsexpanded.weapons.ModWeapons.createItems();
        com.TGaddon.techgunsexpanded.hud.HudTargeting.create();
        com.TGaddon.techgunsexpanded.hud.PredictiveTargeting.create();
        ModRockets.registerEntities();
        com.TGaddon.techgunsexpanded.tools.ModTools.registerEntities();
        com.TGaddon.techgunsexpanded.weapons.ModWeapons.registerEntities();
        // Homing Railgun Ammo: lock-on target, client -> server.
        com.TGaddon.techgunsexpanded.weapons.RailgunLock.init();
        // Breaching shotgun shells: item, Techguns shotgun ammo variant, pellet entity.
        com.TGaddon.techgunsexpanded.ammo.BreachingAmmo.init();
        GameRegistry.registerTileEntity(TileEntityFuelGenerator.class,
                new ResourceLocation(MODID, "fuel_generator"));
        GameRegistry.registerTileEntity(TileEntityFuelGeneratorMk2.class,
                new ResourceLocation(MODID, "fuel_generator_mk2"));
        GameRegistry.registerTileEntity(TileEntityFuelGeneratorMk3.class,
                new ResourceLocation(MODID, "fuel_generator_mk3"));
        GameRegistry.registerTileEntity(TileEntityFuelGeneratorMk4.class,
                new ResourceLocation(MODID, "fuel_generator_mk4"));
        GameRegistry.registerTileEntity(TileEntityFuelGeneratorMk5.class,
                new ResourceLocation(MODID, "fuel_generator_mk5"));
        GameRegistry.registerTileEntity(TileEntityFuelGeneratorMk6.class,
                new ResourceLocation(MODID, "fuel_generator_mk6"));
        GameRegistry.registerTileEntity(TileEntityFuelGeneratorCreative.class,
                new ResourceLocation(MODID, "fuel_generator_creative"));
        GameRegistry.registerTileEntity(TileEntityAdvancedMetalPress.class,
                new ResourceLocation(MODID, "advanced_metal_press"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityProfessionalMetalPress.class,
                new ResourceLocation(MODID, "professional_metal_press"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityEliteMetalPress.class,
                new ResourceLocation(MODID, "elite_metal_press"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityAdvancedAmmoPress.class,
                new ResourceLocation(MODID, "advanced_ammo_press"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityProfessionalAmmoPress.class,
                new ResourceLocation(MODID, "professional_ammo_press"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityEliteAmmoPress.class,
                new ResourceLocation(MODID, "elite_ammo_press"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityAdvancedChargingStation.class,
                new ResourceLocation(MODID, "advanced_charging_station"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityProfessionalChargingStation.class,
                new ResourceLocation(MODID, "professional_charging_station"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityEliteChargingStation.class,
                new ResourceLocation(MODID, "elite_charging_station"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityAdvancedBlastFurnace.class,
                new ResourceLocation(MODID, "advanced_blast_furnace"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityProfessionalBlastFurnace.class,
                new ResourceLocation(MODID, "professional_blast_furnace"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityEliteBlastFurnace.class,
                new ResourceLocation(MODID, "elite_blast_furnace"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityAdvancedGrinder.class,
                new ResourceLocation(MODID, "advanced_grinder"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityProfessionalGrinder.class,
                new ResourceLocation(MODID, "professional_grinder"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityEliteGrinder.class,
                new ResourceLocation(MODID, "elite_grinder"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityAdvancedFabricator.class,
                new ResourceLocation(MODID, "advanced_fabricator_controller"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityProfessionalFabricator.class,
                new ResourceLocation(MODID, "professional_fabricator_controller"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityEliteFabricator.class,
                new ResourceLocation(MODID, "elite_fabricator_controller"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityFabricatorHousing.class,
                new ResourceLocation(MODID, "fabricator_housing"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityBasicUpgradeBench.class,
                new ResourceLocation(MODID, "upgrade_bench"));
        GameRegistry.registerTileEntity(
                com.TGaddon.techgunsexpanded.init.TileEntityEliteUpgradeBench.class,
                new ResourceLocation(MODID, "elite_upgrade_bench"));
        GameRegistry.registerTileEntity(com.TGaddon.techgunsexpanded.explosives.TileDoorCharge.class,
                new ResourceLocation(MODID, "door_charge"));
        NetworkRegistry.INSTANCE.registerGuiHandler(instance, new GuiHandler());
        GameRegistry.registerWorldGenerator(new WorldGenTungstenCarbideOre(), 0);
        logger.info("[TechgunsExpanded] Tungsten Carbide Ore world generator registered (Nether, dim -1)");
    }

    /**
     * Runs after every mod has finished loading, so it has the final say over
     * which oils Techguns knows about. We force the oil worldspawn list and the
     * OIL ore cluster to contain ONLY our oil, so Techguns' Ore Drill and oil
     * deposits always yield our oil and never another mod's.
     *
     * (Recipe recognition of our oil is handled separately in preInit, which
     * intentionally does NOT make it exclusive — other mods' oils still work in
     * recipes, our oil is simply added to the list.)
     */
    @EventHandler
    public void loadComplete(FMLLoadCompleteEvent event) {
        TGFluids.worldspawn_oils.clear();
        TGFluids.worldspawn_oils.add(ModFluids.OIL);

        TGOreClusters.OreCluster oilCluster =
                Techguns.orecluster.getClusterForType(EnumOreClusterType.OIL);
        if (oilCluster != null) {
            oilCluster.getOreEntries().clear();
        }
        Techguns.orecluster.addOreToCluster(
            new FluidStack(ModFluids.OIL, 1000),
            EnumOreClusterType.OIL,
            100
        );

        rebalanceGuns();

        // Wire the new rocket variants into Techguns' launcher. Done here (after
        // Techguns has registered its guns, so ROCKET_PROJECTILES exists). The
        // ammo-change recipe resolves the variant at craft time, so this is early
        // enough.
        ModRockets.injectVariants();
    }

    /**
     * v1.3 weapon rebalance. Runs in loadComplete, after Techguns has finished
     * building its guns. DAMAGE / DAMAGE_MIN go through the official setGunStat
     * API; pellet count (bulletcount) is not exposed by EnumGunStat, so it is
     * set via reflection.
     */
    private void rebalanceGuns() {
        // Laser Rifle: flat 12 -> flat 14 (min set too so it stays flat).
        GenericGun laser = gun("lasergun");
        if (laser != null) {
            laser.setGunStat(EnumGunStat.DAMAGE, 14.0f);
            laser.setGunStat(EnumGunStat.DAMAGE_MIN, 14.0f);
        }

        // Blaster Rifle: 10->17 close, min 8->15 far. Drop distances (25/35) unchanged.
        GenericGun blaster = gun("blasterrifle");
        if (blaster != null) {
            blaster.setGunStat(EnumGunStat.DAMAGE, 17.0f);
            blaster.setGunStat(EnumGunStat.DAMAGE_MIN, 15.0f);
        }

        // Blaster Shotgun: 6->8 per pellet (flat), pellets 4->5.
        GenericGun scatter = gun("scatterbeamrifle");
        if (scatter != null) {
            scatter.setGunStat(EnumGunStat.DAMAGE, 8.0f);
            scatter.setGunStat(EnumGunStat.DAMAGE_MIN, 8.0f);
            setBulletCount(scatter, 5);
        }

        // Power Hammer: melee damage x6. Melee damage isn't in EnumGunStat, so we
        // scale the fields directly (powered 6.0 -> 36.0, unpowered 2.0 -> 12.0).
        GenericGun powerHammer = gun("powerhammer");
        if (powerHammer != null) {
            scaleFloatField(powerHammer, "meleeDamagePwr", 6.0f);
            scaleFloatField(powerHammer, "meleeDamageEmpty", 6.0f);
        }

        // Nuclear Death Ray: damage 6.0 -> 20.0, min damage 1.0 -> 3.5.
        GenericGun nuclearDeathRay = gun("nucleardeathray");
        if (nuclearDeathRay != null) {
            nuclearDeathRay.setGunStat(EnumGunStat.DAMAGE, 20.0f);
            nuclearDeathRay.setGunStat(EnumGunStat.DAMAGE_MIN, 3.5f);
        }
    }

    private static GenericGun gun(String registryName) {
        Item it = Item.REGISTRY.getObject(new ResourceLocation("techguns", registryName));
        return (it instanceof GenericGun) ? (GenericGun) it : null;
    }

    private void setBulletCount(GenericGun g, int count) {
        try {
            java.lang.reflect.Field f = GenericGun.class.getDeclaredField("bulletcount");
            f.setAccessible(true);
            f.setInt(g, count);
        } catch (Exception e) {
            logger.error("[TechgunsExpanded] Could not set bulletcount via reflection", e);
        }
    }

    /** Multiplies a float field of a gun by a factor, reading its current value. */
    private void scaleFloatField(GenericGun g, String field, float factor) {
        try {
            java.lang.reflect.Field f = GenericGun.class.getDeclaredField(field);
            f.setAccessible(true);
            f.setFloat(g, f.getFloat(g) * factor);
        } catch (Exception e) {
            logger.error("[TechgunsExpanded] Could not scale field " + field, e);
        }
    }

    @EventHandler
    public void init(net.minecraftforge.fml.common.event.FMLInitializationEvent event) {
        // Railgun Sniper Rifle 3D model: baked from Techguns' Gauss Rifle model,
        // in init as Techguns does for its own guns.
        if (event.getSide().isClient()) {
            com.TGaddon.techgunsexpanded.init.ClientProxy.registerRailgunRenderer();
            // HUD Targeting System: toggle key, outline updates, inventory-tab button.
            com.TGaddon.techgunsexpanded.hud.HudTargetingClient.init();
            // Predictive Targeting System: lead markers, mode key K, inventory-tab button.
            com.TGaddon.techgunsexpanded.hud.PredictiveTargetingClient.init();
            // Homing Railgun Ammo lock-on (Shift + right mouse button in the scope).
            com.TGaddon.techgunsexpanded.weapons.RailgunLockClient.init();
        }
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        // Door Charge window (Techguns' handler; Techguns added its own in init).
        if (event.getSide().isClient()) {
            com.TGaddon.techgunsexpanded.explosives.DoorChargeGuiRegistration.registerClient();
            com.TGaddon.techgunsexpanded.init.UpgradeBenchGuiRegistration.registerClient();
        } else {
            com.TGaddon.techgunsexpanded.explosives.DoorChargeGuiRegistration.registerServer();
            com.TGaddon.techgunsexpanded.init.UpgradeBenchGuiRegistration.registerServer();
        }

        Item itemShared = Item.REGISTRY.getObject(new ResourceLocation("techguns", "itemshared"));

        // Metal Press: 1x Gold Wire + 1x Diamond -> 1x Diamond Wire
        if (itemShared != null) {
            MetalPressRecipes.addRecipe(
                new ItemStack(itemShared, 1, 63),        // 1x Gold Wire (meta 63)
                new ItemStack(Items.DIAMOND, 1),         // 1x Diamond
                new ItemStack(ModItems.DIAMOND_WIRE, 1), // output: 1x Diamond Wire
                false
            );
        }

        // Metal Press: 1x Copper Nugget + 1x Shotgun Rounds -> 1x Breaching Shotgun Shells.
        // The nugget by ore name: Techguns' copper nugget is optional and may be
        // another mod's in a modpack. Either slot order works.
        MetalPressRecipes.addRecipe(
            "nuggetCopper",
            techguns.TGItems.newStack(techguns.TGItems.SHOTGUN_ROUNDS, 1),
            new ItemStack(com.TGaddon.techgunsexpanded.ammo.BreachingAmmo.BREACHING_SHELLS, 1),
            true
        );

        // Metal Press: 2x Tungsten Carbide Ingot -> 2x Tungsten Carbide Plate
        MetalPressRecipes.addRecipe(
            new ItemStack(ModItems.TUNGSTEN_CARBIDE_INGOT, 1), // 1x Tungsten Carbide Ingot
            new ItemStack(ModItems.TUNGSTEN_CARBIDE_INGOT, 1), // 1x Tungsten Carbide Ingot
            new ItemStack(ModItems.TUNGSTEN_CARBIDE_PLATE, 2), // output: 2x Tungsten Carbide Plate
            false
        );

        // Fabricator: 2x Diamond Block + 2x Anti Gravity Core + 3x Enriched Uranium Block + 4x Tungsten Carbide Block -> 1x Ultratanium Ingot
        if (itemShared != null) {
            ItemStackOreDict inputDiamond  = new ItemStackOreDict(new ItemStack(Blocks.DIAMOND_BLOCK), 1);
            ItemStackOreDict wireAntiGrav  = new ItemStackOreDict(new ItemStack(itemShared, 1, 92), 1); // Anti Gravity Core (meta 92)
            ItemStackOreDict powderUranium = new ItemStackOreDict(new ItemStack(ModBlocks.ENRICHED_URANIUM_BLOCK), 1);
            ItemStackOreDict plateTungsten = new ItemStackOreDict(new ItemStack(ModBlocks.TUNGSTEN_CARBIDE_BLOCK), 1);

            // Register items in Fabricator slot whitelists so the machine knows which slot each item belongs to
            FabricatorRecipe.items_wireslot.add(wireAntiGrav);
            FabricatorRecipe.items_powderslot.add(powderUranium);
            FabricatorRecipe.items_plateslot.add(plateTungsten);

            FabricatorRecipe.addRecipe(
                inputDiamond,  2,
                wireAntiGrav,  2,
                powderUranium, 3,
                plateTungsten, 4,
                new ItemStack(ModItems.ULTRATANIUM_INGOT), 1
            );
        }

        // Fabricator: 1x Laser Rifle + 2x Gold Wire + 1x Mechanical Parts (Carbon)
        //   + 1x Carbon Fibers -> 1x Blaster Shotgun
        // Slots are (main, wire, powder, plate); the Laser Rifle is the core
        // component so it goes in the main slot.
        Item laserRifle    = Item.REGISTRY.getObject(new ResourceLocation("techguns", "lasergun"));
        Item blasterShotgun = Item.REGISTRY.getObject(new ResourceLocation("techguns", "scatterbeamrifle"));
        if (itemShared != null && laserRifle != null && blasterShotgun != null) {
            ItemStackOreDict mainLaser  = new ItemStackOreDict(new ItemStack(laserRifle), 1);
            ItemStackOreDict wireGold   = new ItemStackOreDict(new ItemStack(itemShared, 1, 63), 1); // Gold Wire (meta 63)
            ItemStackOreDict powderMech = new ItemStackOreDict(new ItemStack(itemShared, 1, 59), 1); // Mechanical Parts (Carbon) (meta 59)
            ItemStackOreDict plateCarbon = new ItemStackOreDict(new ItemStack(itemShared, 1, 64), 1); // Carbon Fibers (meta 64)

            // Register non-default items in the Fabricator slot whitelists so the
            // machine accepts each one in its slot. (Main slot needs no whitelist.)
            FabricatorRecipe.items_wireslot.add(wireGold);
            FabricatorRecipe.items_powderslot.add(powderMech);
            FabricatorRecipe.items_plateslot.add(plateCarbon);

            FabricatorRecipe.addRecipe(
                mainLaser,   1,
                wireGold,    2,
                powderMech,  1,
                plateCarbon, 1,
                new ItemStack(blasterShotgun), 1
            );
        }

        // Fabricator: 4x Titanium Ingot + 4x Elite Circuit Board
        //   + 1x Mechanical Parts (Carbon) + 4x Titanium Plate -> 1x Nether Armor Plating
        // Slots are (main, wire, powder, plate).
        if (itemShared != null) {
            ItemStackOreDict mainTitanium   = new ItemStackOreDict(new ItemStack(itemShared, 1, 85), 1); // Titanium Ingot (meta 85)
            ItemStackOreDict wireCircuit    = new ItemStackOreDict(new ItemStack(itemShared, 1, 66), 1); // Elite Circuit Board (meta 66)
            ItemStackOreDict powderMechNap  = new ItemStackOreDict(new ItemStack(itemShared, 1, 59), 1); // Mechanical Parts (Carbon) (meta 59)
            ItemStackOreDict plateTitanium  = new ItemStackOreDict(new ItemStack(itemShared, 1, 54), 1); // Titanium Plate (meta 54)

            // Whitelist the non-default items into their slots. (Main slot needs none.)
            FabricatorRecipe.items_wireslot.add(wireCircuit);
            FabricatorRecipe.items_powderslot.add(powderMechNap);
            FabricatorRecipe.items_plateslot.add(plateTitanium);

            FabricatorRecipe.addRecipe(
                mainTitanium,  4,
                wireCircuit,   4,
                powderMechNap, 1,
                plateTitanium, 4,
                new ItemStack(ModItems.NETHER_ARMOR_PLATING), 1
            );
        }

        // Fabricator: 1x Advanced Cybernetic Parts + 2x Titanium Superwire
        //   + 3x Titanium Ingot + 2x Elite Circuit Board -> 1x Elite Cybernetic Parts
        // Slots are (main, wire, powder, plate); Advanced Cybernetic Parts is the
        // core component so it goes in the main slot.
        if (itemShared != null) {
            ItemStackOreDict mainAdvCyb    = new ItemStackOreDict(new ItemStack(ModItems.ADVANCED_CYBERNETIC_PARTS), 1);
            ItemStackOreDict wireSuper     = new ItemStackOreDict(new ItemStack(ModItems.TITANIUM_SUPERWIRE), 1);
            ItemStackOreDict powderTitanium = new ItemStackOreDict(new ItemStack(itemShared, 1, 85), 1); // Titanium Ingot (meta 85)
            ItemStackOreDict plateCircuit  = new ItemStackOreDict(new ItemStack(itemShared, 1, 66), 1); // Elite Circuit Board (meta 66)

            // Whitelist the non-default items into their slots. (Main slot needs none.)
            FabricatorRecipe.items_wireslot.add(wireSuper);
            FabricatorRecipe.items_powderslot.add(powderTitanium);
            FabricatorRecipe.items_plateslot.add(plateCircuit);

            FabricatorRecipe.addRecipe(
                mainAdvCyb,      1,
                wireSuper,       2,
                powderTitanium,  3,
                plateCircuit,    2,
                new ItemStack(ModItems.ELITE_CYBERNETIC_PARTS), 1
            );
        }

        // Fabricator: 2x Tungsten Carbide Ingot + 2x Advanced Cybernetic Parts
        //   + 1x Mechanical Parts (Titan) + 2x Tungsten Carbide Plate
        //   -> 1x Power Armor Plating Mk2
        // Slots are (main, wire, powder, plate); Tungsten Carbide Ingot is the
        // base material so it goes in the main slot.
        {
            ItemStackOreDict mainTungsten   = new ItemStackOreDict(new ItemStack(ModItems.TUNGSTEN_CARBIDE_INGOT), 1);
            ItemStackOreDict wireAdvCyb     = new ItemStackOreDict(new ItemStack(ModItems.ADVANCED_CYBERNETIC_PARTS), 1);
            ItemStackOreDict powderMechTitan = new ItemStackOreDict(new ItemStack(ModItems.MECHANICAL_PARTS_TITAN), 1);
            ItemStackOreDict plateTC        = new ItemStackOreDict(new ItemStack(ModItems.TUNGSTEN_CARBIDE_PLATE), 1);

            // Whitelist the non-default items into their slots. (Main slot needs none.)
            FabricatorRecipe.items_wireslot.add(wireAdvCyb);
            FabricatorRecipe.items_powderslot.add(powderMechTitan);
            FabricatorRecipe.items_plateslot.add(plateTC);

            FabricatorRecipe.addRecipe(
                mainTungsten,     2,
                wireAdvCyb,       2,
                powderMechTitan,  1,
                plateTC,          2,
                new ItemStack(ModItems.POWER_ARMOR_PLATING_MK2), 1
            );
        }

        // Fabricator: 8x High-Power Rocket + 3x Rocket Engine + 1x Rocket Fairing
        //   + 1x Carbon Plate -> 8x High-Power High-Velocity Rocket
        // Slots are (main, wire, powder, plate); the rockets being upgraded are the
        // base component so they go in the main slot.
        if (itemShared != null) {
            ItemStackOreDict mainRocketHP   = new ItemStackOreDict(new ItemStack(ModRockets.AMMO_HP), 1);
            ItemStackOreDict wireEngine     = new ItemStackOreDict(new ItemStack(ModItems.ROCKET_ENGINE), 1);
            ItemStackOreDict powderFairing  = new ItemStackOreDict(new ItemStack(ModItems.ROCKET_FAIRING), 1);
            ItemStackOreDict plateCarbonHV  = new ItemStackOreDict(new ItemStack(itemShared, 1, 53), 1); // Carbon Plate (meta 53)

            // Whitelist the non-default items into their slots. (Main slot needs none.)
            FabricatorRecipe.items_wireslot.add(wireEngine);
            FabricatorRecipe.items_powderslot.add(powderFairing);
            FabricatorRecipe.items_plateslot.add(plateCarbonHV);

            FabricatorRecipe.addRecipe(
                mainRocketHP,   8,
                wireEngine,     3,
                powderFairing,  1,
                plateCarbonHV,  1,
                // The stack's own count is what JEI shows (Techguns' FabricatorRecipe
                // lists outputItem as it is); the 8 after it is what the Fabricator
                // actually makes. Both 8, so JEI shows the real result.
                new ItemStack(ModRockets.AMMO_HP_HV, 8), 8
            );
        }

        // Metal Press: 1x Titanium Plate + 1x Blaze Rod -> 2x Mechanical Parts (Titan)
        if (itemShared != null) {
            MetalPressRecipes.addRecipe(
                new ItemStack(itemShared, 1, 54),               // Titanium Plate (meta 54)
                new ItemStack(Items.BLAZE_ROD),                 // Blaze Rod
                new ItemStack(ModItems.MECHANICAL_PARTS_TITAN, 2), // output: 2 (as Techguns' Mechanical Parts)
                false
            );
        }

        // Metal Press: 1x Tungsten Carbide Plate + 1x Overheated Blaze Rod
        //   -> 2x Mechanical Parts (Tungsten Carbide)
        MetalPressRecipes.addRecipe(
            new ItemStack(ModItems.TUNGSTEN_CARBIDE_PLATE),            // Tungsten Carbide Plate
            new ItemStack(ModItems.OVERHEATED_BLAZE_ROD),             // Overheated Blaze Rod
            new ItemStack(ModItems.MECHANICAL_PARTS_TUNGSTEN_CARBIDE, 2), // output: 2 (as Techguns' Mechanical Parts)
            false
        );

        // Blast Furnace: 1x Magma Block + 1x Blaze Rod -> 1x Overheated Blaze Rod
        // Signature (input1, input2, output, int, int); Techguns' own recipes pass
        // a constant 10 as the first int and a per-recipe duration (ticks) as the second.
        BlastFurnaceRecipes.addRecipe(
            new ItemStack(Blocks.MAGMA),                    // Magma Block
            new ItemStack(Items.BLAZE_ROD),                 // Blaze Rod
            new ItemStack(ModItems.OVERHEATED_BLAZE_ROD),   // output
            10,                                             // XP / heat (Techguns default)
            200                                             // duration in ticks
        );

        // Reaction Chamber: 1x Tungsten Carbide Ore + Creeper Acid (5000mb, consumes 250mb) + Heatray Focus
        //   -> 1x Thumb Tungsten Ore + 2x Titanium Ore
        Fluid creeperAcid = FluidRegistry.getFluid("creeper_acid");
        if (itemShared != null && creeperAcid != null) {
            ReactionChamberRecipe.addRecipe(
                "techguns_expanded:thumb_tungsten_ore",
                new ItemStackOreDict(new ItemStack(ModBlocks.TUNGSTEN_CARBIDE_ORE), 1),
                new ItemStack(itemShared, 1, 104),         // Heatray Focus (meta 104)
                creeperAcid,
                new ItemStack[]{
                    new ItemStack(ModItems.THUMB_TUNGSTEN_ORE, 1),
                    new ItemStack(itemShared, 2, 78)        // 2x Titanium Ore (meta 78)
                },
                2,                                          // ticks (Recipe Ticks)
                1,                                          // requiredCompletion
                6,                                          // preferredIntensity (Starting Intensity)
                0,                                          // intensityMargin
                5,                                          // liquidLevel (50% = 5 buckets = 5000mb)
                250,                                        // liquidConsumtion (mb consumed)
                0.0f,                                       // instability
                ReactionChamberRecipe.RiskType.BREAK_ITEM,
                1000                                        // RF per reaction tick
            );
        }

        // Cooling Liquid Bottle: 4x Ice + 1x Diamond + Water Bottle + 2000mb Water -> Cooling Liquid Bottle
        // Either input order (swap = true): the Chem Lab takes the first item
        // put in as input 1, and a Diamond (also used for Carbon Fibers) went
        // there first, after which the Ice was refused as input 2. The bottle
        // is a real Water Bottle (a potion with no potion tag shows as
        // "Uncraftable Potion" in JEI); the Chem Lab compares item and meta only.
        ChemLabRecipes.addRecipe(
            new ItemStack(Blocks.ICE, 4), 4,
            new ItemStack(Items.DIAMOND, 1), 1,
            net.minecraft.potion.PotionUtils.addPotionToItemStack(new ItemStack(Items.POTIONITEM, 1, 0),
                    net.minecraft.init.PotionTypes.WATER), 1,
            new FluidStack(FluidRegistry.WATER, 2000),
            null,
            new ItemStack(ModItems.COOLING_LIQUID_BOTTLE),
            true,
            20
        );

        // Reaction Chamber: the Plasma Emitter is a beam focus (as Techguns'
        // Heat Ray: 100 RF per reaction tick, its sound).
        techguns.tileentities.operation.ReactionBeamFocus.addBeamFocus(new ItemStack(ModItems.PLASMA_EMITTER), 100,
                techguns.TGSounds.REACTION_CHAMBER_HEATRAY_WORK);

        addReactionChamberRecipes();

        // Upgrade Bench: HUD Targeting System (Elite Upgrade Bench only).
        com.TGaddon.techgunsexpanded.hud.HudTargeting.addUpgradeRecipe();
        // Upgrade Bench: Predictive Targeting System (Elite Upgrade Bench only).
        com.TGaddon.techgunsexpanded.hud.PredictiveTargeting.addUpgradeRecipe();

        rebalanceReactionChamber();
        addOtherOilsAsFuel();
        addPermanentFallbackRecipes();
        fixGrinderGunRecipes();
    }

    /**
     * Techguns' Grinder recipes for guns match the input's item damage, and
     * expect 0. Some gun crafting recipes give the gun damage (an empty
     * magazine: Infiltrator, M4 with an empty mag, Combat Shotgun), and an
     * old-style gun keeps its ammo as damage; until Techguns turns that into
     * its ammo tag (which crafting outside the crafting table, or a crafting
     * mod, may skip) such a gun matched no recipe and the Grinder took it but
     * never ground it. Recipes for damageable items (guns, tools) now match
     * the item whatever its damage. Used by Techguns' Grinder and ours.
     */
    private static void fixGrinderGunRecipes() {
        java.util.List<techguns.tileentities.operation.GrinderRecipes.GrinderRecipe> recipes =
                techguns.tileentities.operation.GrinderRecipes.recipes;
        int fixed = 0;
        for (int i = 0; i < recipes.size(); i++) {
            techguns.tileentities.operation.GrinderRecipes.GrinderRecipe r = recipes.get(i);
            if (r.getClass() != techguns.tileentities.operation.GrinderRecipes.GrinderRecipe.class) {
                continue; // chance and armor recipes keep their own matching
            }
            java.util.List<java.util.List<ItemStack>> inputs = r.getItemInputs();
            if (inputs.isEmpty() || inputs.get(inputs.size() - 1).size() != 1) {
                continue;
            }
            ItemStack in = inputs.get(inputs.size() - 1).get(0);
            if (in.isEmpty() || !in.getItem().isDamageable()) {
                continue;
            }
            recipes.set(i, new AnyDamageGrinderRecipe(in, r));
            fixed++;
        }
        logger.info("[TechgunsExpanded] Grinder: " + fixed + " gun/tool recipes now accept any damage");
    }

    /** A Techguns Grinder recipe that matches its input item whatever the item's damage. */
    private static class AnyDamageGrinderRecipe extends techguns.tileentities.operation.GrinderRecipes.GrinderRecipe {

        private final net.minecraft.item.Item item;
        private final techguns.tileentities.operation.GrinderRecipes.GrinderRecipe original;

        AnyDamageGrinderRecipe(ItemStack input, techguns.tileentities.operation.GrinderRecipes.GrinderRecipe original) {
            super(new techguns.util.ItemStackOreDict(input, 1), outputsOf(original));
            this.item = input.getItem();
            this.original = original;
        }

        private static ItemStack[] outputsOf(techguns.tileentities.operation.GrinderRecipes.GrinderRecipe r) {
            java.util.List<ItemStack> out = new java.util.ArrayList<>();
            for (java.util.List<ItemStack> l : r.getItemOutputs()) {
                out.addAll(l);
            }
            return out.toArray(new ItemStack[0]);
        }

        @Override
        public boolean matchesInput(techguns.util.ItemStackOreDict input) {
            return input.item != null && !input.item.isEmpty() && input.item.getItem() == this.item;
        }

        @Override
        public techguns.tileentities.operation.MachineOperation getOperation(ItemStack input,
                                                                            techguns.tileentities.GrinderTileEnt tile) {
            return this.original.getOperation(input, tile);
        }
    }

    /**
     * Techguns' Reaction Chamber recipes take far too much energy. JEI shows
     * the energy per reaction tick times the required completion; these
     * divide the energy per reaction tick (RFTick), so the whole reaction
     * takes that much less.
     */
    private static void rebalanceReactionChamber() {
        divideReactionEnergy("RC_URANIUM", 8);    // Enriched Uranium: 1,000,000 -> 125,000 FE
        divideReactionEnergy("RC_UV_WHEAT", 5);   // Wheat from seeds:   250,000 ->  50,000 FE
        divideReactionEnergy("RC_BLAZEROD", 8);   // Blaze Rod:          750,000 ->  93,750 FE
        divideReactionEnergy("RC_GLOWSTONE", 8);  // Glowstone:          750,000 ->  93,750 FE
        divideReactionEnergy("RC_LASER_FOCUS", 10); // Laser Focus:      500,000 ->  50,000 FE
        divideReactionEnergy("RC_ANTIGRAV", 10);  // Anti-Gravity Core: 3,500,000 -> 350,000 FE
    }

    private static void divideReactionEnergy(String id, int divisor) {
        ReactionChamberRecipe recipe = ReactionChamberRecipe.getByKey(id);
        if (recipe != null) {
            recipe.RFTick = Math.max(1, recipe.RFTick / divisor);
        } else {
            logger.warn("[TechgunsExpanded] Reaction Chamber recipe " + id + " not found, energy not changed");
        }
    }

    /** Mekanism's Liquid Ethene (its Rotary Condensentrator turns Ethene gas into it). */
    private static final String MEKANISM_LIQUID_ETHENE = "liquidethene";

    /**
     * Our Reaction Chamber recipes (Techguns' ReactionChamberRecipe; the chamber
     * must hold exactly liquidLevel buckets, and the whole of it is used).
     *
     * Plasma Hardened Laser Barrel (from a Shielded Titanium Barrel) and
     * Railgun Sniper Barrel (from a Gauss Rifle Barrel), same recipe: Plasma Emitter
     * focus, intensity 8 (stable: no instability, so it stays at 8), 2 reaction
     * ticks both needed, 5000 RF each = 10000 RF; failure: the item breaks
     * (the mildest risk). Liquid:
     *  - 6000 mB Water, always;
     *  - or, with Mekanism, 3000 mB of its Liquid Ethene ("liquidethene" only:
     *    the balance is for Mekanism's ethylene, no other mod's).
     */
    private static void addReactionChamberRecipes() {
        net.minecraftforge.fluids.Fluid ethene = net.minecraftforge.fml.common.Loader.isModLoaded("mekanism")
                ? FluidRegistry.getFluid(MEKANISM_LIQUID_ETHENE) : null;
        addPlasmaBarrelRecipe("TGE_PLASMA_HARDENED_LASER_BARREL", techguns.TGItems.BARREL_TITANIUM,
                new ItemStack(ModItems.PLASMA_HARDENED_LASER_BARREL), ethene);
        addPlasmaBarrelRecipe("TGE_RAILGUN_SNIPER_BARREL", techguns.TGItems.BARREL_GAUSS,
                new ItemStack(ModItems.RAILGUN_SNIPER_BARREL), ethene);
        logger.info("[TechgunsExpanded] Reaction Chamber: Plasma Hardened Laser Barrel, Railgun Sniper Barrel (water"
                + (ethene != null ? ", Mekanism liquid ethene" : "; no Mekanism liquid ethene") + ")");
    }

    /** One barrel recipe as described above (water, and Mekanism liquid ethene if there). */
    private static void addPlasmaBarrelRecipe(String id, ItemStack inputBarrel, ItemStack out,
                                              net.minecraftforge.fluids.Fluid ethene) {
        ItemStack plasmaEmitter = new ItemStack(ModItems.PLASMA_EMITTER);
        ItemStackOreDict input = new ItemStackOreDict(techguns.TGItems.newStack(inputBarrel, 1));
        ReactionChamberRecipe.addRecipe(id, input, plasmaEmitter, FluidRegistry.WATER, new ItemStack[] {out},
                2, 2, 8, 0, 6, 6000, 0.0F, ReactionChamberRecipe.RiskType.BREAK_ITEM, 5000);
        if (ethene != null) {
            ReactionChamberRecipe.addRecipe(id + "_ETHENE", input, plasmaEmitter, ethene,
                    new ItemStack[] {out.copy()}, 2, 2, 8, 0, 3, 3000, 0.0F,
                    ReactionChamberRecipe.RiskType.BREAK_ITEM, 5000);
        }
    }

    /**
     * Every oil works like ours. Techguns knows two lists: oils (config
     * FluidListOil: "oil", "crude_oil", ... - only Raw Plastic) and fuels
     * (FluidListFuel: "fuel", "diesel", ... - Fuel Tank, TGX, High Velocity
     * Rocket, and fuel for the Ore Drill). Our oil is in both; another mod's
     * oil (Galacticraft's is "oil") only in the first, so it made plastic and
     * nothing else. Each oil that is not a fuel yet becomes one: added to the
     * fuels list (the Ore Drill reads it while running, JEI when it loads) and
     * given the fuel recipes Techguns made for the fuels it knew (its recipes
     * were built in the recipe registry event, before this), with Techguns'
     * amounts:
     *  - Fuel Tank: Empty Fuel Tank (flask slot) + 250 mB;
     *  - TGX: Gunpowder + Lapis + 250 mB;
     *  - High Velocity Rocket: Rocket + 125 mB.
     */
    private static void addOtherOilsAsFuel() {
        ItemStack fuelTank = techguns.TGItems.newStack(techguns.TGItems.FUEL_TANK, 1);
        ItemStack fuelTankEmpty = techguns.TGItems.newStack(techguns.TGItems.FUEL_TANK_EMPTY, 1);
        StringBuilder added = new StringBuilder();
        for (net.minecraftforge.fluids.Fluid f : new java.util.ArrayList<>(TGFluids.oils)) {
            if (f == null || TGFluids.fuels.contains(f)) {
                continue;
            }
            TGFluids.fuels.add(f);
            ChemLabRecipes.addRecipe((ItemStack) null, 0, (ItemStack) null, 0, fuelTankEmpty, 1,
                    new FluidStack(f, 250), null, fuelTank, false, 1);
            ChemLabRecipes.addRecipe("gunpowder", 1, "gemLapis", 1, null, 0,
                    new FluidStack(f, 250), null, techguns.TGItems.newStack(techguns.TGItems.TGX, 1), true, 20);
            ChemLabRecipes.addRecipe(techguns.TGItems.newStack(techguns.TGItems.ROCKET, 1), 1, (ItemStack) null, 0,
                    null, 0, new FluidStack(f, 125), null,
                    techguns.TGItems.newStack(techguns.TGItems.ROCKET_HIGH_VELOCITY, 1), false, 5);
            added.append(added.length() == 0 ? "" : ", ").append(f.getName());
        }
        logger.info("[TechgunsExpanded] Oils now also used as fuel: "
                + (added.length() == 0 ? "none (no other mod's oil)" : added));
    }

    /**
     * Techguns' Chem Lab recipes for when there is no oil or fuel: it adds
     * them only if no oil / fuel fluid exists. Our oil counts as both, so
     * Techguns would drop them; oil is hard to get, so they stay, always, and
     * oil is just the other way to make these:
     *  - Raw Plastic: Raw Rubber + Coal + 1000 mB Water;
     *  - TGX: Gunpowder + Lapis + 500 mB Lava;
     *  - High Velocity Rocket: Rocket + 250 mB Lava;
     *  - Fuel Tank: Empty Fuel Tank + 1000 mB Lava (a bucket per tank; with
     *    fuel or oil it is 250 mB) - see addLavaFuelTankRecipe.
     * (TGX and the rocket Techguns keeps itself when its config
     * keepLavaRecipesWhenFuelIsPresent is on: then they are not added twice.)
     */
    private static void addPermanentFallbackRecipes() {
        ChemLabRecipes.addRecipe("itemRawRubber", 1, new ItemStack(Items.COAL, 1), 1, null, 0,
                new FluidStack(TGFluids.WATER, 1000), null, techguns.TGItems.newStack(techguns.TGItems.RAW_PLASTIC, 1),
                true, 25);
        if (!techguns.TGConfig.keepLavaRecipesWhenFuelIsPresent) {
            ChemLabRecipes.addRecipe("gunpowder", 1, "gemLapis", 1, null, 0,
                    new FluidStack(FluidRegistry.LAVA, 500), null, techguns.TGItems.newStack(techguns.TGItems.TGX, 1),
                    true, 20);
            ChemLabRecipes.addRecipe(techguns.TGItems.newStack(techguns.TGItems.ROCKET, 1), 1, (ItemStack) null, 0,
                    null, 0, new FluidStack(TGFluids.LAVA, 250), null,
                    techguns.TGItems.newStack(techguns.TGItems.ROCKET_HIGH_VELOCITY, 1), false, 5);
        }
        addLavaFuelTankRecipe();
    }

    /** Lava per Fuel Tank: one bucket (fuel / oil: 250 mB). */
    private static final int LAVA_PER_FUEL_TANK = 1000;

    /**
     * Filling Fuel Tanks with lava.
     *
     * Techguns' lava recipe has the Empty Fuel Tank in the Chem Lab's first
     * input slot, its fuel recipes in the flask (bottle) slot. Once any fuel
     * recipe exists (our oil is a fuel) the Chem Lab lets an Empty Fuel Tank
     * only into the flask slot, so the lava recipe could never be used. Every
     * lava recipe with the tank in an input slot (ours before 1.4, Techguns'
     * own with keepLavaRecipesWhenFuelIsPresent) is removed, and the lava
     * recipe is added the way the fuel ones are: tank in the flask slot.
     */
    private static void addLavaFuelTankRecipe() {
        ItemStack fuelTank = techguns.TGItems.newStack(techguns.TGItems.FUEL_TANK, 1);
        ItemStack fuelTankEmpty = techguns.TGItems.newStack(techguns.TGItems.FUEL_TANK_EMPTY, 1);
        java.util.Iterator<ChemLabRecipes.ChemLabRecipe> it = ChemLabRecipes.getRecipes().iterator();
        int removed = 0;
        while (it.hasNext()) {
            ChemLabRecipes.ChemLabRecipe r = it.next();
            if (r.slot1 != null && r.slot1.isEqualWithOreDict(fuelTankEmpty)
                    && r.output != null && r.output.isItemEqual(fuelTank)) {
                it.remove();
                removed++;
            }
        }
        ChemLabRecipes.addRecipe((ItemStack) null, 0, (ItemStack) null, 0, fuelTankEmpty, 1,
                new FluidStack(TGFluids.LAVA, LAVA_PER_FUEL_TANK), null, fuelTank, false, 1);
        logger.info("[TechgunsExpanded] Fuel Tank: lava recipe in the flask slot (" + LAVA_PER_FUEL_TANK
                + " mB), " + removed + " unusable input-slot recipe(s) removed");
    }

}
