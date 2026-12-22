package com.TGaddon.techgunsexpanded.init;

import techguns.Techguns;
import techguns.tileentities.UpgradeBenchTileEnt;

/**
 * Techguns' own Upgrade Bench is the Advanced Upgrade Bench (tier 2): its
 * window entry in Techguns' handler is replaced with one on our tiered
 * container (upgrades up to level 2). Called in postInit, after Techguns has
 * added its own windows, on both sides in the same order (the window ids are
 * handed out in order).
 */
public final class UpgradeBenchGuiRegistration {

    private UpgradeBenchGuiRegistration() {
    }

    /** Dedicated server: the container only. */
    public static void registerServer() {
        Techguns.proxy.getGuihandlers().<UpgradeBenchTileEnt>addEntry(UpgradeBenchTileEnt.class,
                ContainerTieredUpgradeBench::advanced);
    }

    /** Client (also the single-player server): window and container. */
    public static void registerClient() {
        Techguns.proxy.getGuihandlers().<UpgradeBenchTileEnt>addEntry(UpgradeBenchTileEnt.class,
                GuiTieredUpgradeBench::advanced, ContainerTieredUpgradeBench::advanced);
    }
}
