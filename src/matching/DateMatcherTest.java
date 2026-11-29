
package matching;

import item.Item;

public class DateMatcherTest {

    public static void main(String[] args) {

        DateMatcher matcher = new DateMatcher();

        Item lost = new Item(
            1, "Phone", "Black phone",
            "Electronics", "Hostel",
            "2026-11-20", "Lost"
        );

        Item sameDate = new Item(
            2, "Phone", "Black phone",
            "Electronics", "Hostel",
            "2026-11-20", "Found"
        );

        Item withinTwoDays = new Item(
            3, "Phone", "Black phone",
            "Electronics", "Hostel",
            "2026-11-22", "Found"
        );

        Item beyondTwoDays = new Item(
            4, "Phone", "Black phone",
            "Electronics", "Hostel",
            "2026-11-24", "Found"
        );

        System.out.println(matcher.matches(lost, sameDate));

        System.out.println(matcher.matches(lost, withinTwoDays));

        System.out.println(matcher.matches(lost, beyondTwoDays));
    }
}
