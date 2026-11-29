
package matching;

import item.Item;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

public class DateMatcher {

    public boolean matches(Item lostItem, Item foundItem) {

        if (lostItem == null || foundItem == null) {
            return false;
        }

        String lostDate = lostItem.getItemDate();
        String foundDate = foundItem.getItemDate();

        if (lostDate == null || foundDate == null) {
            return false;
        }

        try {
            LocalDate date1 = LocalDate.parse(lostDate.trim());
            LocalDate date2 = LocalDate.parse(foundDate.trim());

            long difference = Math.abs(
                ChronoUnit.DAYS.between(date1, date2)
            );

            return difference <= 2;

        } catch (DateTimeParseException e) {
            return false;
        }
    }
}

