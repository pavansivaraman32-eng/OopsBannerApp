/**
 * OOPSBannerApp
 * A Java program that prints the word "OOPS" as an ASCII banner
 * using String.join() instead of the + operator.
 *
 * @author pavan
 * @version 1.0
 */
public class Uc3{

    public static void main(String[] args) {

        System.out.println(String.join(" ",
                "  *****  ", "  *****  ", " ******  ", "  *****  "));

        System.out.println(String.join(" ",
                " *     * ", " *     * ", " *     * ", " *     * "));

        System.out.println(String.join(" ",
                "*       *", "*       *", " *     * ", "*       "));

        System.out.println(String.join(" ",
                "*       *", "*       *", " ******  ", "  ***** "));

        System.out.println(String.join(" ",
                "*       *", "*       *", " *       ", "       *"));

        System.out.println(String.join(" ",
                " *     * ", " *     * ", " *       ", " *     *"));

        System.out.println(String.join(" ",
                "  *****  ", "  *****  ", " *       ", "  ***** "));
    }
}
