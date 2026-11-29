
package matching;

import item.Item;

public class LocationMatcher {

    public boolean matches(Item lostItem, Item foundItem) {

        if (lostItem == null || foundItem == null) {
            return false;
        }

        String lostLocation = lostItem.getLocation();
        String foundLocation = foundItem.getLocation();

        if (lostLocation == null || foundLocation == null) {
            return false;
        }

        lostLocation = lostLocation.trim();
        foundLocation = foundLocation.trim();

        if (lostLocation.isEmpty() || foundLocation.isEmpty()) {
            return false;
        }

        return lostLocation.equalsIgnoreCase(foundLocation);
    }
}
