package com.TGaddon.techgunsexpanded.init;

/**
 * Window layout of a multi-line Charging Station (MachineLayout): each line is
 * the Charging Station's slot group - input, the lightning arrow to its
 * right, the output after it - placed in two columns. All tiers keep
 * Techguns' window size: the lines fill the empty space above the player
 * inventory, two per row.
 */
public final class ChargingStationLayout extends MachineLayout {

    /** The output slot, right of the input. */
    public static final int OUTPUT_DX = 49;
    /** The lightning arrow (fills to the right): its sprite size. */
    public static final int ARROW_W = 26;
    public static final int ARROW_H = 10;
    /** JEI's click area round the arrow (Techguns': 38, 18, 28 x 12 for the input at 19, 17). */
    public static final int CLICK_DX = 19;
    public static final int CLICK_DY = 1;
    public static final int CLICK_W = 28;
    public static final int CLICK_H = 12;

    /** The two columns and the two rows. */
    private static final int COL1 = 19;
    private static final int COL2 = 92;
    private static final int ROW1 = INPUTS_Y;
    private static final int ROW2 = 39;

    /** Advanced: two lines side by side. */
    public static final ChargingStationLayout ADVANCED = new ChargingStationLayout("advanced_charging_station_gui",
            new int[] {COL1, COL2}, new int[] {ROW1, ROW1});

    /** Professional: three lines, two in the first row. */
    public static final ChargingStationLayout PROFESSIONAL = new ChargingStationLayout(
            "professional_charging_station_gui",
            new int[] {COL1, COL2, COL1}, new int[] {ROW1, ROW1, ROW2});

    /** Elite: four lines, two rows of two. */
    public static final ChargingStationLayout ELITE = new ChargingStationLayout("elite_charging_station_gui",
            new int[] {COL1, COL2, COL1, COL2}, new int[] {ROW1, ROW1, ROW2, ROW2});

    private ChargingStationLayout(String texture, int[] lineX, int[] lineY) {
        // The arrow: 20 right of the input, 2 lower; its sprite is at (0, 167), below the window.
        super(texture, lineX, lineY, 20, 2, 0, BASE_WIDTH, UPGRADE_X, UPGRADE_Y, 0, 167);
    }
}
