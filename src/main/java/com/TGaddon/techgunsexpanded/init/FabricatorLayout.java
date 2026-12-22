package com.TGaddon.techgunsexpanded.init;

/**
 * Window layout of a multi-line Fabricator (MachineLayout). Techguns'
 * Fabricator window spreads one line over the whole window (input, wires,
 * powder, plate, a 90 pixel arrow below, the output); here each line is one
 * compact row: input, wires, powder, plate, a shorter arrow (filling to the
 * right), output.
 *  - Advanced: two rows in Techguns' window size.
 *  - Professional, Elite: two columns of rows in a wider window (318 pixels,
 *    drawn by the window itself; player inventory centred), the upgrade slot
 *    bottom right.
 */
public final class FabricatorLayout extends MachineLayout {

    /** The wire, powder and plate slots, right of the input. */
    public static final int WIRES_DX = 21;
    public static final int POWDER_DX = 39;
    public static final int PLATE_DX = 57;
    /** The arrow's background, relative to the input. */
    public static final int ARROW_BG_DX = 76;
    public static final int ARROW_BG_DY = 3;
    public static final int ARROW_BG_W = 42;
    public static final int ARROW_BG_H = 12;
    /** The progress sprite (fills to the right): width when full, height. */
    public static final int ARROW_W = 39;
    public static final int ARROW_H = 11;
    /** The output slot. */
    public static final int OUTPUT_DX = 122;

    public static final int WIDE = 318;
    private static final int COL1 = 19;
    private static final int COL2 = 169;
    private static final int ROW1 = INPUTS_Y;
    private static final int ROW2 = 39;
    private static final int WIDE_UPGRADE_X = COL2 + OUTPUT_DX;

    /** Advanced: two rows. */
    public static final FabricatorLayout ADVANCED = new FabricatorLayout("advanced_fabricator_gui",
            new int[] {COL1, COL1}, new int[] {ROW1, ROW2}, BASE_WIDTH, UPGRADE_X, 256);

    /** Professional: three lines, two in the first row (wider window). */
    public static final FabricatorLayout PROFESSIONAL = new FabricatorLayout("professional_fabricator_gui",
            new int[] {COL1, COL2, COL1}, new int[] {ROW1, ROW1, ROW2}, WIDE, WIDE_UPGRADE_X, 512);

    /** Elite: four lines, two rows of two (wider window). */
    public static final FabricatorLayout ELITE = new FabricatorLayout("elite_fabricator_gui",
            new int[] {COL1, COL2, COL1, COL2}, new int[] {ROW1, ROW1, ROW2, ROW2}, WIDE, WIDE_UPGRADE_X, 512);

    private FabricatorLayout(String texture, int[] lineX, int[] lineY, int width, int upgradeX, int textureWidth) {
        // The progress sprite sits one pixel inside the arrow background; it is at (0, 171), below the window.
        super(texture, lineX, lineY, ARROW_BG_DX + 1, ARROW_BG_DY + 1, 0, width, upgradeX, UPGRADE_Y, 0, 171,
                textureWidth, 256);
    }
}
