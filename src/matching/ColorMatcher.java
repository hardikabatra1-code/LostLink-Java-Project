
package matching;

public class ColorMatcher {

    public boolean matches(String lostColor, String foundColor) {

        if (lostColor == null || foundColor == null) {
            return false;
        }

        String color1 = lostColor.trim();
        String color2 = foundColor.trim();

        if (color1.isEmpty() || color2.isEmpty()) {
            return false;
        }

        return color1.equalsIgnoreCase(color2);
    }
}

