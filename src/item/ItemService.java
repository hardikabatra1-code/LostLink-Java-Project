
package item;

import security.SecretSecurity;

public class ItemService {

    private ItemDAO itemDAO;

    public ItemService() {
        itemDAO = new ItemDAO();
    }

    // REPORT LOST ITEM
    public boolean reportLostItem(String name, String description,
            String category, String location, String itemDate,
            String lastSeenDate, String reward, String secret,
            int userId) {

        try {
            String salt = SecretSecurity.generateSalt();
            String hash = SecretSecurity.hashSecret(secret, salt);

            LostItem lostItem = new LostItem(
                    0, name, description, category, location,
                    itemDate, "OPEN", lastSeenDate, reward,
                    hash, salt, SecretSecurity.getIterations()
            );

            boolean result = itemDAO.addItem(lostItem, userId, "LOST");

            if (result) {
                System.out.println("Lost item reported successfully!");
            } else {
                System.out.println("Failed to report lost item.");
            }

            return result;

        } catch (Exception e) {
            System.out.println("Error protecting secret detail.");
            return false;
        }
    }

    public int reportLostItemWithVerification(String name, String description, String category,
            String color, String location, String itemDate, String lastSeenDate, String reward,
            int userId, char[] verificationDetail) {
        LostItem lostItem = new LostItem(0, name, description, category, color, location,
                itemDate, "OPEN", lastSeenDate, reward);
        int itemId = itemDAO.addItemReturningId(lostItem, userId, "LOST");
        if (itemId <= 0) return -1;
        if (verificationDetail != null && verificationDetail.length >= 4) {
            recovery.RecoveryService recovery = new recovery.RecoveryService();
            if (!recovery.storeLostItemSecret(itemId, verificationDetail)) {
                System.out.println("Item saved, but verification detail could not be secured. Contact support before recovery.");
            }
        }
        System.out.println("Lost item reported successfully. Item ID: " + itemId);
        return itemId;
    }

    // REPORT FOUND ITEM
    public boolean reportFoundItem(String name, String description,
            String category, String location, String itemDate,
            String foundDate, String currentLocation, int userId) {

        FoundItem foundItem = new FoundItem(
                0, name, description, category, location,
                itemDate, "OPEN", foundDate, currentLocation, false
        );

        boolean result = itemDAO.addItem(foundItem, userId, "FOUND");

        if (result) {
            System.out.println("Found item reported successfully!");

            // Automatically search for matching lost items
            itemDAO.findPotentialMatches(
                    name, category, location, foundDate
            );

        } else {
            System.out.println("Failed to report found item.");
        }

        return result;
    }

    public boolean reportFoundItem(String name, String description, String category, String color,
            String location, String itemDate, String foundDate, String currentLocation, int userId) {
        FoundItem foundItem = new FoundItem(0, name, description, category, color, location,
                itemDate, "OPEN", foundDate, currentLocation, false);
        boolean result = itemDAO.addItem(foundItem, userId, "FOUND");
        System.out.println(result ? "Found item reported successfully!" : "Failed to report found item.");
        return result;
    }

    // VIEW LOST ITEMS
    public void viewLostItems() {
        itemDAO.viewItems("LOST");
    }

    // VIEW FOUND ITEMS
    public void viewFoundItems() {
        itemDAO.viewItems("FOUND");
    }

    // ADMIN: VIEW ALL REPORTS
    public void viewAllItems() {
        itemDAO.viewAllItems();
    }

    // ADMIN: VIEW ARCHIVED REPORTS
    public void viewArchivedItems() {
        itemDAO.viewArchivedItems();
    }

    // SEARCH ITEMS
    public void searchItems(String keyword) {
        itemDAO.searchItems(keyword);
    }

    // VERIFY ITEM OWNER
   public boolean verifyItemOwner(int itemId, String enteredSecret) {

    recovery.RecoveryService recoveryService =
            new recovery.RecoveryService();

    boolean result = recoveryService.verifyLostItemSecret(
            itemId,
            enteredSecret.toCharArray()
    );

    if (result) {
        System.out.println("Owner verification successful!");
    } else {
        System.out.println("Owner verification failed!");
    }

    return result;
}

    // UPDATE ITEM STATUS
    public boolean updateItemStatus(int itemId, String status) {

        boolean result = itemDAO.updateItemStatus(itemId, status);

        if (result) {
            System.out.println("Item status updated successfully!");
        } else {
            System.out.println("Failed to update item status. Check Item ID.");
        }

        return result;
    }

    // VIEW ADMIN STATISTICS
    public void viewStatistics() {
        itemDAO.viewStatistics();
    }
// RENEW EXPIRED ITEM
public boolean renewItem(int itemId, int userId) {
    boolean result = itemDAO.renewItem(itemId, userId);

    if (result) {
        System.out.println("Item renewed successfully for 30 days!");
    } else {
        System.out.println("Renewal failed. Check Item ID, ownership or item status.");
    }

    return result;
}
}
