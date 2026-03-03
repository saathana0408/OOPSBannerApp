public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        // Print OOPS (O O P S)
        for (int i = 0; i < oPattern.length; i++) {
            System.out.println(
                    oPattern[i] + "  " +
                    oPattern[i] + "  " +
                    pPattern[i] + "  " +
                    sPattern[i]
            );
        }
    }

    // Method to generate O pattern
    public static String[] getOPattern() {
        return new String[]{
                "  *  ",
                " *   * ",
                "*     *",
                "*     *",
                "*     *",
                " *   * ",
                "  *  "
        };
    }

    // Method to generate P pattern
    public static String[] getPPattern() {
        return new String[]{
                " **  ",
                " *   * ",
                " *   * ",
                " **  ",
                " *     ",
                " *     ",
                " *     "
        };
    }

    // Method to generate S pattern
    public static String[] getSPattern() {
        return new String[]{
                "  ** ",
                " *     ",
                " *     ",
                "  *  ",
                "     * ",
                "     * ",
                " **  "
        };
    }
}