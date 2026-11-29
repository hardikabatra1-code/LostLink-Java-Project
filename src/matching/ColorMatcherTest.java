
package matching;

public class ColorMatcherTest {

    public static void main(String[] args) {

        ColorMatcher matcher = new ColorMatcher();

        System.out.println(matcher.matches("Blue", "Blue"));
        System.out.println(matcher.matches("Red", "Blue"));
        System.out.println(matcher.matches("BLACK", "black"));
        System.out.println(matcher.matches(null, "Blue"));
        System.out.println(matcher.matches("   ", "Blue"));
        System.out.println(matcher.matches("Blue", "  Blue  "));
    }
}
