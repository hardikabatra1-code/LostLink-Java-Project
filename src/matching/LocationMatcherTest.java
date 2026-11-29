
package matching;

import item.Item;

public class LocationMatcherTest {

    public static void main(String[] args) {

        LocationMatcher matcher = new LocationMatcher();

        Item lost = new Item(
            1, "Phone", "Black phone",
            "Electronics", "Hostel",
            "2026-11-20", "Lost"
        );

        Item found = new Item(
            2, "Phone", "Black phone",
            "Electronics", "Hostel",
            "2026-11-20", "Found"
        );

        Item different = new Item(
            3, "Phone", "Black phone",
            "Electronics", "Library",
            "2026-11-20", "Found"
        );

        System.out.println(matcher.matches(lost, found));
        System.out.println(matcher.matches(lost, different));
    }
}
