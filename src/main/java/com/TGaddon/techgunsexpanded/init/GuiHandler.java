package com.TGaddon.techgunsexpanded.init;

import com.TGaddon.techgunsexpanded.tools.ContainerLaserDrill;
import com.TGaddon.techgunsexpanded.tools.ContainerLaserDrillUpgrades;
import com.TGaddon.techgunsexpanded.tools.GuiLaserDrill;
import com.TGaddon.techgunsexpanded.tools.GuiLaserDrillUpgrades;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler {

    /** Advanced Metal Press window (two press lines). */
    public static final int ADVANCED_METAL_PRESS = 7;

    /** Professional Metal Press window (three press lines). */
    public static final int PROFESSIONAL_METAL_PRESS = 10;

    /** Elite Metal Press window (four press lines). */
    public static final int ELITE_METAL_PRESS = 11;

    /** Advanced Ammo Press window (two press lines). */
    public static final int ADVANCED_AMMO_PRESS = 12;

    /** Professional Ammo Press window (three press lines, wider window). */
    public static final int PROFESSIONAL_AMMO_PRESS = 13;

    /** Elite Ammo Press window (four press lines, extra wide window). */
    public static final int ELITE_AMMO_PRESS = 14;

    /** Advanced Charging Station window (two lines). */
    public static final int ADVANCED_CHARGING_STATION = 15;

    /** Professional Charging Station window (three lines). */
    public static final int PROFESSIONAL_CHARGING_STATION = 16;

    /** Elite Charging Station window (four lines). */
    public static final int ELITE_CHARGING_STATION = 17;

    /** Advanced Blast Furnace window (two lines). */
    public static final int ADVANCED_BLAST_FURNACE = 18;

    /** Professional Blast Furnace window (three lines, wider window). */
    public static final int PROFESSIONAL_BLAST_FURNACE = 19;

    /** Elite Blast Furnace window (four lines, wider window). */
    public static final int ELITE_BLAST_FURNACE = 20;

    /** Advanced Grinder window (Techguns' Grinder window, 2x speed). */
    public static final int ADVANCED_GRINDER = 21;

    /** Professional Grinder window (Techguns' Grinder window, 4x speed). */
    public static final int PROFESSIONAL_GRINDER = 22;

    /** Elite Grinder window (Techguns' Grinder window, 10x speed). */
    public static final int ELITE_GRINDER = 23;

    /** Advanced Fabricator window (two lines). */
    public static final int ADVANCED_FABRICATOR = 24;

    /** Professional Fabricator window (three lines, wider window). */
    public static final int PROFESSIONAL_FABRICATOR = 25;

    /** Elite Fabricator window (four lines, wider window). */
    public static final int ELITE_FABRICATOR = 26;

    /** Upgrade Bench window (tier 1: level 1 upgrades). */
    public static final int UPGRADE_BENCH = 27;

    /** Elite Upgrade Bench window (tier 3: upgrades up to level 3). */
    public static final int ELITE_UPGRADE_BENCH = 28;

    /** Laser Drill settings window - bound to the drill in hand, not to a block. */
    public static final int LASER_DRILL = 8;

    /** Laser Drill upgrades window (Tab in the settings window). */
    public static final int LASER_DRILL_UPGRADES = 9;

    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id == LASER_DRILL) {
            return new ContainerLaserDrill(player);
        }
        if (id == LASER_DRILL_UPGRADES) {
            return new ContainerLaserDrillUpgrades(player);
        }
        TileEntity te = world.getTileEntity(new BlockPos(x, y, z));
        if (id == 0 && te instanceof TileEntityFuelGenerator) {
            return new ContainerFuelGenerator(player.inventory, (TileEntityFuelGenerator) te);
        }
        if (id == 1 && te instanceof TileEntityFuelGeneratorMk2) {
            return new ContainerFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk2) te);
        }
        if (id == 2 && te instanceof TileEntityFuelGeneratorMk3) {
            return new ContainerFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk3) te);
        }
        if (id == 3 && te instanceof TileEntityFuelGeneratorMk4) {
            return new ContainerFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk4) te);
        }
        if (id == 4 && te instanceof TileEntityFuelGeneratorMk5) {
            return new ContainerFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk5) te);
        }
        if (id == 5 && te instanceof TileEntityFuelGeneratorMk6) {
            return new ContainerFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk6) te);
        }
        if (id == 6 && te instanceof TileEntityFuelGeneratorCreative) {
            return new ContainerFuelGenerator(player.inventory, (TileEntityFuelGeneratorCreative) te);
        }
        if (id == ADVANCED_METAL_PRESS && te instanceof TileEntityAdvancedMetalPress) {
            return new ContainerAdvancedMetalPress(player.inventory, (TileEntityAdvancedMetalPress) te);
        }
        if (id == PROFESSIONAL_METAL_PRESS && te instanceof TileEntityProfessionalMetalPress) {
            return new ContainerMultiLineMetalPress(player.inventory, (TileEntityProfessionalMetalPress) te,
                    MetalPressLayout.PROFESSIONAL);
        }
        if (id == ELITE_METAL_PRESS && te instanceof TileEntityEliteMetalPress) {
            return new ContainerMultiLineMetalPress(player.inventory, (TileEntityEliteMetalPress) te,
                    MetalPressLayout.ELITE);
        }
        if (id == ADVANCED_AMMO_PRESS && te instanceof TileEntityAdvancedAmmoPress) {
            return new ContainerMultiLineAmmoPress(player.inventory, (TileEntityAdvancedAmmoPress) te,
                    AmmoPressLayout.ADVANCED);
        }
        if (id == PROFESSIONAL_AMMO_PRESS && te instanceof TileEntityProfessionalAmmoPress) {
            return new ContainerMultiLineAmmoPress(player.inventory, (TileEntityProfessionalAmmoPress) te,
                    AmmoPressLayout.PROFESSIONAL);
        }
        if (id == ELITE_AMMO_PRESS && te instanceof TileEntityEliteAmmoPress) {
            return new ContainerMultiLineAmmoPress(player.inventory, (TileEntityEliteAmmoPress) te,
                    AmmoPressLayout.ELITE);
        }
        if (id == ADVANCED_CHARGING_STATION && te instanceof TileEntityAdvancedChargingStation) {
            return new ContainerMultiLineChargingStation(player.inventory, (TileEntityAdvancedChargingStation) te,
                    ChargingStationLayout.ADVANCED);
        }
        if (id == PROFESSIONAL_CHARGING_STATION && te instanceof TileEntityProfessionalChargingStation) {
            return new ContainerMultiLineChargingStation(player.inventory, (TileEntityProfessionalChargingStation) te,
                    ChargingStationLayout.PROFESSIONAL);
        }
        if (id == ELITE_CHARGING_STATION && te instanceof TileEntityEliteChargingStation) {
            return new ContainerMultiLineChargingStation(player.inventory, (TileEntityEliteChargingStation) te,
                    ChargingStationLayout.ELITE);
        }
        if (id == ADVANCED_BLAST_FURNACE && te instanceof TileEntityAdvancedBlastFurnace) {
            return new ContainerMultiLineBlastFurnace(player.inventory, (TileEntityAdvancedBlastFurnace) te,
                    BlastFurnaceLayout.ADVANCED);
        }
        if (id == PROFESSIONAL_BLAST_FURNACE && te instanceof TileEntityProfessionalBlastFurnace) {
            return new ContainerMultiLineBlastFurnace(player.inventory, (TileEntityProfessionalBlastFurnace) te,
                    BlastFurnaceLayout.PROFESSIONAL);
        }
        if (id == ELITE_BLAST_FURNACE && te instanceof TileEntityEliteBlastFurnace) {
            return new ContainerMultiLineBlastFurnace(player.inventory, (TileEntityEliteBlastFurnace) te,
                    BlastFurnaceLayout.ELITE);
        }
        if (id == ADVANCED_GRINDER && te instanceof TileEntityAdvancedGrinder) {
            return new ContainerTieredGrinder(player.inventory, (TileEntityAdvancedGrinder) te);
        }
        if (id == PROFESSIONAL_GRINDER && te instanceof TileEntityProfessionalGrinder) {
            return new ContainerTieredGrinder(player.inventory, (TileEntityProfessionalGrinder) te);
        }
        if (id == ELITE_GRINDER && te instanceof TileEntityEliteGrinder) {
            return new ContainerTieredGrinder(player.inventory, (TileEntityEliteGrinder) te);
        }
        if (id == ADVANCED_FABRICATOR && te instanceof TileEntityAdvancedFabricator) {
            return new ContainerMultiLineFabricator(player.inventory, (TileEntityAdvancedFabricator) te,
                    FabricatorLayout.ADVANCED);
        }
        if (id == PROFESSIONAL_FABRICATOR && te instanceof TileEntityProfessionalFabricator) {
            return new ContainerMultiLineFabricator(player.inventory, (TileEntityProfessionalFabricator) te,
                    FabricatorLayout.PROFESSIONAL);
        }
        if (id == ELITE_FABRICATOR && te instanceof TileEntityEliteFabricator) {
            return new ContainerMultiLineFabricator(player.inventory, (TileEntityEliteFabricator) te,
                    FabricatorLayout.ELITE);
        }
        if (id == UPGRADE_BENCH && te instanceof TileEntityBasicUpgradeBench) {
            return ContainerTieredUpgradeBench.of(player.inventory, (TileEntityBasicUpgradeBench) te);
        }
        if (id == ELITE_UPGRADE_BENCH && te instanceof TileEntityEliteUpgradeBench) {
            return ContainerTieredUpgradeBench.of(player.inventory, (TileEntityEliteUpgradeBench) te);
        }
        return null;
    }

    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id == LASER_DRILL) {
            return new GuiLaserDrill(player);
        }
        if (id == LASER_DRILL_UPGRADES) {
            return new GuiLaserDrillUpgrades(player);
        }
        TileEntity te = world.getTileEntity(new BlockPos(x, y, z));
        if (id == 0 && te instanceof TileEntityFuelGenerator) {
            return new GuiFuelGenerator(player.inventory, (TileEntityFuelGenerator) te);
        }
        if (id == 1 && te instanceof TileEntityFuelGeneratorMk2) {
            return new GuiFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk2) te);
        }
        if (id == 2 && te instanceof TileEntityFuelGeneratorMk3) {
            return new GuiFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk3) te);
        }
        if (id == 3 && te instanceof TileEntityFuelGeneratorMk4) {
            return new GuiFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk4) te);
        }
        if (id == 4 && te instanceof TileEntityFuelGeneratorMk5) {
            return new GuiFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk5) te);
        }
        if (id == 5 && te instanceof TileEntityFuelGeneratorMk6) {
            return new GuiFuelGenerator(player.inventory, (TileEntityFuelGeneratorMk6) te);
        }
        if (id == 6 && te instanceof TileEntityFuelGeneratorCreative) {
            return new GuiFuelGenerator(player.inventory, (TileEntityFuelGeneratorCreative) te);
        }
        if (id == ADVANCED_METAL_PRESS && te instanceof TileEntityAdvancedMetalPress) {
            return new GuiAdvancedMetalPress(player.inventory, (TileEntityAdvancedMetalPress) te);
        }
        if (id == PROFESSIONAL_METAL_PRESS && te instanceof TileEntityProfessionalMetalPress) {
            return new GuiProfessionalMetalPress(player.inventory, (TileEntityProfessionalMetalPress) te);
        }
        if (id == ELITE_METAL_PRESS && te instanceof TileEntityEliteMetalPress) {
            return new GuiEliteMetalPress(player.inventory, (TileEntityEliteMetalPress) te);
        }
        if (id == ADVANCED_AMMO_PRESS && te instanceof TileEntityAdvancedAmmoPress) {
            return new GuiAdvancedAmmoPress(player.inventory, (TileEntityAdvancedAmmoPress) te);
        }
        if (id == PROFESSIONAL_AMMO_PRESS && te instanceof TileEntityProfessionalAmmoPress) {
            return new GuiProfessionalAmmoPress(player.inventory, (TileEntityProfessionalAmmoPress) te);
        }
        if (id == ELITE_AMMO_PRESS && te instanceof TileEntityEliteAmmoPress) {
            return new GuiEliteAmmoPress(player.inventory, (TileEntityEliteAmmoPress) te);
        }
        if (id == ADVANCED_CHARGING_STATION && te instanceof TileEntityAdvancedChargingStation) {
            return new GuiAdvancedChargingStation(player.inventory, (TileEntityAdvancedChargingStation) te);
        }
        if (id == PROFESSIONAL_CHARGING_STATION && te instanceof TileEntityProfessionalChargingStation) {
            return new GuiProfessionalChargingStation(player.inventory, (TileEntityProfessionalChargingStation) te);
        }
        if (id == ELITE_CHARGING_STATION && te instanceof TileEntityEliteChargingStation) {
            return new GuiEliteChargingStation(player.inventory, (TileEntityEliteChargingStation) te);
        }
        if (id == ADVANCED_BLAST_FURNACE && te instanceof TileEntityAdvancedBlastFurnace) {
            return new GuiAdvancedBlastFurnace(player.inventory, (TileEntityAdvancedBlastFurnace) te);
        }
        if (id == PROFESSIONAL_BLAST_FURNACE && te instanceof TileEntityProfessionalBlastFurnace) {
            return new GuiProfessionalBlastFurnace(player.inventory, (TileEntityProfessionalBlastFurnace) te);
        }
        if (id == ELITE_BLAST_FURNACE && te instanceof TileEntityEliteBlastFurnace) {
            return new GuiEliteBlastFurnace(player.inventory, (TileEntityEliteBlastFurnace) te);
        }
        if (id == ADVANCED_GRINDER && te instanceof TileEntityAdvancedGrinder) {
            return new GuiAdvancedGrinder(player.inventory, (TileEntityAdvancedGrinder) te);
        }
        if (id == PROFESSIONAL_GRINDER && te instanceof TileEntityProfessionalGrinder) {
            return new GuiProfessionalGrinder(player.inventory, (TileEntityProfessionalGrinder) te);
        }
        if (id == ELITE_GRINDER && te instanceof TileEntityEliteGrinder) {
            return new GuiEliteGrinder(player.inventory, (TileEntityEliteGrinder) te);
        }
        if (id == ADVANCED_FABRICATOR && te instanceof TileEntityAdvancedFabricator) {
            return new GuiAdvancedFabricator(player.inventory, (TileEntityAdvancedFabricator) te);
        }
        if (id == PROFESSIONAL_FABRICATOR && te instanceof TileEntityProfessionalFabricator) {
            return new GuiProfessionalFabricator(player.inventory, (TileEntityProfessionalFabricator) te);
        }
        if (id == ELITE_FABRICATOR && te instanceof TileEntityEliteFabricator) {
            return new GuiEliteFabricator(player.inventory, (TileEntityEliteFabricator) te);
        }
        if (id == UPGRADE_BENCH && te instanceof TileEntityBasicUpgradeBench) {
            return new GuiUpgradeBench(player.inventory, (TileEntityBasicUpgradeBench) te);
        }
        if (id == ELITE_UPGRADE_BENCH && te instanceof TileEntityEliteUpgradeBench) {
            return new GuiEliteUpgradeBench(player.inventory, (TileEntityEliteUpgradeBench) te);
        }
        return null;
    }
}
