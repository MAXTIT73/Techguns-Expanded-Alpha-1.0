package com.TGaddon.techgunsexpanded.init;

/**
 * Window layout of a multi-line Blast Furnace (MachineLayout). Techguns' Blast
 * Furnace window spreads one line over the whole window (two inputs, a 90
 * pixel arrow below, the output); here each line is one compact row: input,
 * input, a shorter arrow (filling to the right), output.
 *  - Advanced: two rows in Techguns' window size.
 *  - Professional, Elite: two columns of rows in a wider window (240 pixels,
 *    player inventory centred), the upgrade slot bottom right.
 */
public final class BlastFurnaceLayout extends MachineLayout {

    /** The second input, right of the first. */
    public static final int INPUT2_DX = 20;
    /** The arrow's background, relative to the first input. */
    public static final int ARROW_BG_DX = 38;
    public static final int ARROW_BG_DY = 3;
    public static final int ARROW_BG_W = 42;
    public static final int ARROW_BG_H = 12;
    /** The progress sprite (fills to the right): width when full, height. */
    public static final int ARROW_W = 39;
    public static final int ARROW_H = 11;
    /** The output slot. */
    public static final int OUTPUT_DX = 84;

    public static final int WIDE = 240;
    private static final int COL1 = 19;
    private static final int COL2 = 130;
    private static final int ROW1 = INPUTS_Y;
    private static final int ROW2 = 39;
    private static final int WIDE_UPGRADE_X = 214;

    /** Advanced: two rows. */
    public static final BlastFurnaceLayout ADVANCED = new BlastFurnaceLayout("advanced_blast_furnace_gui",
            new int[] {COL1, COL1}, new int[] {ROW1, ROW2}, BASE_WIDTH, UPGRADE_X);

    /** Professional: three lines, two in the first row (wider window). */
    public static final BlastFurnaceLayout PROFESSIONAL = new BlastFurnaceLayout("professional_blast_furnace_gui",
            new int[] {COL1, COL2, COL1}, new int[] {ROW1, ROW1, ROW2}, WIDE, WIDE_UPGRADE_X);

    /** Elite: four lines, two rows of two (wider window). */
    public static final BlastFurnaceLayout ELITE = new BlastFurnaceLayout("elite_blast_furnace_gui",
            new int[] {COL1, COL2, COL1, COL2}, new int[] {ROW1, ROW1, ROW2, ROW2}, WIDE, WIDE_UPGRADE_X);

    private BlastFurnaceLayout(String texture, int[] lineX, int[] lineY, int width, int upgradeX) {
        // The progress sprite sits one pixel inside the arrow background; it is at (0, 171), below the window (its row 0 at 170 is blank).
        super(texture, lineX, lineY, ARROW_BG_DX + 1, ARROW_BG_DY + 1, 0, width, upgradeX, UPGRADE_Y, 0, 171);
    }
}
