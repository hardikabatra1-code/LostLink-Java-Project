
package matching;

import item.Item;

public class ColorMatcherTest {

    public static void main(String[] args) {

        ColorMatcher matcher = new ColorMatcher();

        Item a = new Item(1, "Bottle", "Blue bottle",
                "Bottle", "Blue", "Library",
                "2026-12-10", "OPEN");

        Item b = new Item(2, "Bottle", "Blue bottle",
                "Bottle", "Blue", "Canteen",
                "2026-12-11", "OPEN");

        Item c = new Item(3, "Bag", "Red bag",
                "Bag", "Red", "Library",
                "2026-12-10", "OPEN");

        System.out.println(matcher.matches(a, b)); // true
        System.out.println(matcher.matches(a, c)); // false
        System.out.println(matcher.matches(null, b)); // false
    }
}
