package com.TGaddon.techgunsexpanded.init;

/**
 * Block of a multi-line Charging Station: Techguns' OBJ model with the tier's
 * texture (see the blockstate), turned by facing (BlockMultiLineFacingMachine);
 * a tile entity renderer adds the items being charged.
 */
public class BlockMultiLineChargingStation extends BlockMultiLineFacingMachine {

    public BlockMultiLineChargingStation(String name,
                                         java.util.function.Supplier<? extends TileEntityMultiLineChargingStation> tile,
                                         int guiId) {
        super(name, tile, guiId);
    }
}
