
package matching;

import item.Item;
import java.util.Locale;

public class ColorMatcher {

    public boolean matches(Item a, Item b) {

        if (a == null || b == null ||
            a.getColor() == null || b.getColor() == null) {
            return false;
        }

        String x = norm(a.getColor());
        String y = norm(b.getColor());

        return !x.isEmpty() && x.equals(y);
    }

    private String norm(String s) {
        return s.trim().toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", " ");
    }
}
