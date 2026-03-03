public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] lines = new String[7];

String[] lines = {
    String.join(" ", "  *   ", "   *  ", "  **** ", " *** "),
    String.join(" ", "*   *  ", "*   *  ", "*   *  ", "*     "),
    String.join(" ", "*   *  ", "*   *  ", "*   *  ", "*     "),
    String.join(" ", "*   *  ", "*   *  ", "****", "     **  "),
    String.join(" ", "*   *  ", "*   *   ","*      ", "     * "),
    String.join(" ", /* paste your old elements from lines[5] */),
    String.join(" ", /* paste your old elements from lines[6] */)
};
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
