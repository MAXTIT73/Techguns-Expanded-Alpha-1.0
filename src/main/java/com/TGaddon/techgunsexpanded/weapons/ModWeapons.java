package com.TGaddon.techgunsexpanded.weapons;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.util.ResourceLocation;
import techguns.TGItems;
import techguns.TGSounds;
import techguns.TGuns;
import techguns.Techguns;
import techguns.items.guns.EnumCrosshairStyle;
import techguns.items.guns.GenericGun;
import techguns.items.guns.ProjectileSelector;
import techguns.items.guns.ammo.AmmoTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import techguns.items.guns.ammo.AmmoType;
import net.minecraftforge.fml.common.registry.EntityRegistry;

/**
 * Guns added by this mod.
 *
 * Blaster Rifle MK2: Techguns' Blaster Rifle (same model, ammo - Energy
 * Cells -, bolts, sounds, scope) with light-blue parts on its skin and, compared
 * with the Blaster Rifle as this mod sets it (TechgunsExpanded: damage 17,
 * 15 at range):
 *  - damage x1.2: 20.4, 18 at range (same drop distances 25-35);
 *  - fire rate x2: 2.5 ticks between shots instead of 5 (ItemBlasterRifleMk2);
 *  - spread /1.5: 0.025 -> 0.01667.
 * Its effects are the Blaster Rifle's in blue: the bolt (BlueBlasterProjectile,
 * RenderBlueBlasterProjectile), the impact (particles/blaster_mk2_fx.txt), the
 * muzzle flash (ClientProxy) and the muzzle light.
 */
public final class ModWeapons {

    public static final String BLASTER_RIFLE_MK2_NAME = "blaster_rifle_mk2";

    /** Skin: Techguns' blasterrifle.png with blue elements (scripts/blaster_mk2.py). Path without .png. */
    public static final ResourceLocation BLASTER_RIFLE_MK2_TEX =
            new ResourceLocation(TechgunsExpanded.MODID, "textures/guns/blaster_rifle_mk2");

    /** The Blaster Rifle's values as this mod sets them, and the MK2's multipliers. */
    public static final float BLASTER_DAMAGE = 17.0F;
    public static final float BLASTER_DAMAGE_MIN = 15.0F;
    public static final float BLASTER_SPREAD = 0.025F;
    public static final float MK2_DAMAGE_MULT = 1.2F;
    public static final float MK2_SPREAD_DIV = 1.5F;

    public static ItemBlasterRifleMk2 BLASTER_RIFLE_MK2;

    /**
     * Railgun Sniper Rifle: Techguns' Gauss Rifle (model, sounds, ammo - Gauss
     * Rifle Slugs / Energy Cells -, bolt action, scope, clip, reload) with:
     *  - damage x2: 40 -> 80 (the Gauss has no damage drop);
     *  - projectile speed x2: 5 -> 10;
     *  - spread /1.5: 0.025 -> 0.01667;
     *  - armor penetration x1.5: 2 -> 3;
     *  - range x1.5: 90 -> 135 blocks (Techguns' "TTL" is the range in
     *    blocks: the projectile lives range / speed ticks).
     * White parts of the
     * skin black, light-blue parts red; all its effects red (RailgunProjectile,
     * RenderRailgunProjectile, particles/railgun_fx.txt, red muzzle wave and
     * scope - ClientProxy; textures: scripts/railgun_tex.py, effects:
     * scripts/railgun_fx.py).
     */
    public static GenericGun RAILGUN_SNIPER_RIFLE;

    public static final String RAILGUN_SNIPER_RIFLE_NAME = "railgun_sniper_rifle";

    /** Skin, without .png. */
    public static final ResourceLocation RAILGUN_SNIPER_RIFLE_TEX =
            new ResourceLocation(TechgunsExpanded.MODID, "textures/guns/railgun_sniper_rifle");

    /** The Gauss Rifle's values (TGuns.gaussrifle), and the Railgun's multipliers. */
    public static final float GAUSS_DAMAGE = 40.0F;
    public static final float GAUSS_BULLET_SPEED = 5.0F;
    public static final float GAUSS_SPREAD = 0.025F;
    public static final float GAUSS_PENETRATION = 2.0F;   // PENETRATION_MED_HIGH
    public static final int GAUSS_RANGE = 90;             // MAX_RANGE_SNIPER
    public static final float RAILGUN_DAMAGE_MULT = 2.0F;
    public static final float RAILGUN_SPEED_MULT = 2.0F;
    public static final float RAILGUN_SPREAD_DIV = 1.5F;
    public static final float RAILGUN_PENETRATION_MULT = 1.5F;
    public static final float RAILGUN_RANGE_MULT = 1.5F;

    /** Gauss Rifle Slugs / Energy Cells -> red slugs (as TGuns.GAUSS_PROJECTILES). */
    public static ProjectileSelector<RailgunProjectile> RAILGUN_PROJECTILES;

    /**
     * The Railgun's own ammo type: a copy of Techguns' Gauss Rifle ammo
     * (Gauss Rifle Slugs + Energy Cell, empty cell back) plus the
     * "barricade_piercing" variant (Barricade Piercing Ammo + Energy Cell).
     * Its own, so the Gauss Rifle does not get the new variant.
     */
    public static AmmoType RAILGUN_AMMO;
    public static final String VARIANT_BARRICADE_PIERCING = "barricade_piercing";
    public static final String VARIANT_HOMING = "homing";
    public static final String VARIANT_ANTIMATTER = "antimatter";
    public static Item BARRICADE_PIERCING_AMMO;
    public static Item HOMING_RAILGUN_AMMO;
    public static Item ANTIMATTER_RAILGUN_BULLET;

    /** Entity id of the railgun slug. */
    private static final int RAILGUN_ENTITY_ID = 7;

    /** Entity id of the Barricade Piercing railgun slug. */
    private static final int PIERCING_RAILGUN_ENTITY_ID = 9;

    /** Entity id of the Homing railgun slug. */
    private static final int HOMING_RAILGUN_ENTITY_ID = 10;

    /** Energy Cells -> blue bolts (as TGuns.BLASTER_ENERGYCELL_PROJECTILES). */
    public static ProjectileSelector<BlueBlasterProjectile> BLUE_BLASTER_PROJECTILES;

    /** Entity id of the blue bolt (0-3 rockets, 4-5 Laser Drill). */
    private static final int BLUE_BLASTER_ENTITY_ID = 8;   // was 6, which the breaching pellet also used

    /** preInit: the blue bolt entity (Techguns' tracking range for bullets). */
    public static void registerEntities() {
        EntityRegistry.registerModEntity(
                new ResourceLocation(TechgunsExpanded.MODID, "blue_blaster_projectile"),
                BlueBlasterProjectile.class, "blue_blaster_projectile", BLUE_BLASTER_ENTITY_ID,
                TechgunsExpanded.instance, 128, 1, true);
        EntityRegistry.registerModEntity(
                new ResourceLocation(TechgunsExpanded.MODID, "railgun_projectile"),
                RailgunProjectile.class, "railgun_projectile", RAILGUN_ENTITY_ID,
                TechgunsExpanded.instance, 128, 1, true);
        EntityRegistry.registerModEntity(
                new ResourceLocation(TechgunsExpanded.MODID, "railgun_projectile_piercing"),
                PiercingRailgunProjectile.class, "railgun_projectile_piercing", PIERCING_RAILGUN_ENTITY_ID,
                TechgunsExpanded.instance, 128, 1, true);
        EntityRegistry.registerModEntity(
                new ResourceLocation(TechgunsExpanded.MODID, "railgun_projectile_homing"),
                HomingRailgunProjectile.class, "railgun_projectile_homing", HOMING_RAILGUN_ENTITY_ID,
                TechgunsExpanded.instance, 128, 1, true);
    }

    private ModWeapons() {
    }

    /** preInit (after Techguns' preInit made its projectile selectors): create the items. */
    @SuppressWarnings("unchecked")
    public static void createItems() {
        BLUE_BLASTER_PROJECTILES = new ProjectileSelector<>(AmmoTypes.ENERGY_CELL,
                new BlueBlasterProjectile.Factory());
        ItemBlasterRifleMk2 gun = new ItemBlasterRifleMk2(BLASTER_RIFLE_MK2_NAME,
                BLUE_BLASTER_PROJECTILES,
                50,     // clip, as the Blaster Rifle
                // Reload: the Blaster Rifle's 45. Techguns blocks firing for
                // reloadtime - minFiretime after a reload; the MK2's minFiretime
                // is 3 (the Blaster's 5), so 43 keeps the same pause.
                43,
                BLASTER_DAMAGE * MK2_DAMAGE_MULT,
                TGSounds.BLASTER_RIFLE_FIRE, TGSounds.LASERGUN_RELOAD,
                60,     // range (ticks to live), as the Blaster Rifle
                BLASTER_SPREAD / MK2_SPREAD_DIV);

        // GenericItem adds every item to TGItems.ITEMLIST (Techguns registers
        // that list itself) and names it "techguns.<name>": take it out and keep
        // our own name, as for the Laser Drill.
        TGItems.ITEMLIST.remove(gun);
        gun.setUnlocalizedName(BLASTER_RIFLE_MK2_NAME);
        gun.setCreativeTab(Techguns.tabTechgun);

        // Everything else as TGuns.blasterrifle.
        gun.setZoom(0.5F, true, 0.75F, true);
        gun.setAIStats(24.0F, 30, 5, 3);
        gun.setTexture(BLASTER_RIFLE_MK2_TEX);
        gun.setDamageDrop(25, 35, BLASTER_DAMAGE_MIN * MK2_DAMAGE_MULT);
        gun.setPenetration(1.0F);
        // Blue muzzle light (the Blaster's is red); Techguns shows it only with Albedo.
        gun.setMuzzleLight(0.2F, 0.6F, 1.0F);
        gun.setCrossHair(EnumCrosshairStyle.HORIZONTAL_TWO_PART);

        BLASTER_RIFLE_MK2 = gun;

        createRailgun();
    }

    /** As TGuns.gaussrifle, value for value, except the stats above, projectile, skin and light colour. */
    @SuppressWarnings("unchecked")
    private static void createRailgun() {
        BARRICADE_PIERCING_AMMO = new ItemRailgunAmmo("barricade_piercing_ammo", 3);
        HOMING_RAILGUN_AMMO = new ItemRailgunAmmo("homing_railgun_ammo", 3);
        ANTIMATTER_RAILGUN_BULLET = new ItemRailgunAmmo("antimatter_railgun_bullet", 2);
        RAILGUN_AMMO = new AmmoType(
                new ItemStack[] {TGItems.GAUSSRIFLE_SLUGS, TGItems.ENERGY_CELL},
                new ItemStack[] {ItemStack.EMPTY, TGItems.ENERGY_CELL_EMPTY},
                new ItemStack[] {TGItems.GAUSSRIFLE_SLUGS, ItemStack.EMPTY}, 1);
        RAILGUN_AMMO.addVariant(VARIANT_BARRICADE_PIERCING,
                new ItemStack[] {new ItemStack(BARRICADE_PIERCING_AMMO), TGItems.ENERGY_CELL},
                new ItemStack[] {new ItemStack(BARRICADE_PIERCING_AMMO), ItemStack.EMPTY});
        RAILGUN_AMMO.addVariant(VARIANT_HOMING,
                new ItemStack[] {new ItemStack(HOMING_RAILGUN_AMMO), TGItems.ENERGY_CELL},
                new ItemStack[] {new ItemStack(HOMING_RAILGUN_AMMO), ItemStack.EMPTY});
        RAILGUN_AMMO.addVariant(VARIANT_ANTIMATTER,
                new ItemStack[] {new ItemStack(ANTIMATTER_RAILGUN_BULLET), TGItems.ENERGY_CELL},
                new ItemStack[] {new ItemStack(ANTIMATTER_RAILGUN_BULLET), ItemStack.EMPTY});
        RAILGUN_PROJECTILES = new ProjectileSelector<>(RAILGUN_AMMO,
                new RailgunProjectile.Factory(), new PiercingRailgunProjectile.Factory(),
                new HomingRailgunProjectile.Factory(), new AntimatterRailgunFactory());
        GenericGun gun = new ItemRailgunSniperRifle(RAILGUN_SNIPER_RIFLE_NAME, RAILGUN_PROJECTILES,
                true,   // semi-auto (bolt action)
                30,     // min fire time
                8,      // clip
                60,     // reload
                GAUSS_DAMAGE * RAILGUN_DAMAGE_MULT,
                TGSounds.GAUSS_RIFLE_FIRE, TGSounds.GAUSS_RIFLE_RELOAD,
                Math.round(GAUSS_RANGE * RAILGUN_RANGE_MULT),
                GAUSS_SPREAD / RAILGUN_SPREAD_DIV);
        TGItems.ITEMLIST.remove(gun);
        gun.setUnlocalizedName(RAILGUN_SNIPER_RIFLE_NAME);
        gun.setCreativeTab(Techguns.tabTechgun);
        gun.setZoom(0.35F, true, 0.0F, true);
        gun.setBulletSpeed(GAUSS_BULLET_SPEED * RAILGUN_SPEED_MULT);
        gun.setAIStats(36.0F, 30, 0, 0);          // RANGE_FAR
        gun.setRechamberSound(TGSounds.GAUSS_RIFLE_RECHAMBER);
        gun.setRecoiltime(8);
        gun.setTexture(RAILGUN_SNIPER_RIFLE_TEX);
        gun.setTurretPosOffset(0, -0.02F, 0.12F);
        gun.setMuzzleLight(1.0F, 0.2F, 0.1F);      // Gauss: 0, 0.8, 1 (light blue)
        gun.setForwardOffset(0.45F);
        gun.setPenetration(GAUSS_PENETRATION * RAILGUN_PENETRATION_MULT);
        gun.setCrossHair(EnumCrosshairStyle.HORIZONTAL_TWO_PART_LARGE);
        // Homing ammo lock: 20 ticks to lock, held 80 more (as the Grim Reaper).
        // Only used by RailgunLockClient and Techguns' lock HUD.
        gun.setLockOn(20, 80);
        RAILGUN_SNIPER_RIFLE = gun;
    }
}
