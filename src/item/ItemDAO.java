
package item;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import database.DatabaseConnection;
import security.SecretSecurity;

public class ItemDAO {

    // AUTOMATICALLY ARCHIVE EXPIRED ITEMS
    private void archiveExpiredItems() {

        String query = "UPDATE items SET archived = 1 "
                + "WHERE expiry_date < CURDATE() "
                + "AND archived = 0";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            int count = ps.executeUpdate();

            if (count > 0) {
                System.out.println(count + " expired report(s) archived.");
            }

        } catch (SQLException e) {
            System.out.println("Error archiving expired items: " + e.getMessage());
        }
    }

    // ADD LOST OR FOUND ITEM
    public boolean addItem(Item item, int userId, String itemType) {

        String query = "INSERT INTO items "
                + "(item_name, description, category, location, item_date, "
                + "item_type, status, user_id, last_seen_date, reward, "
                + "found_date, current_location, submitted_to_staff, "
                + "secret_hash, secret_salt, secret_iterations, "
                + "expiry_date, archived) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
                + "DATE_ADD(CURDATE(), INTERVAL 30 DAY), 0)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, item.getItemName());
            ps.setString(2, item.getDescription());
            ps.setString(3, item.getCategory());
            ps.setString(4, item.getLocation());
            ps.setString(5, item.getItemDate());
            ps.setString(6, itemType);
            ps.setString(7, item.getStatus());
            ps.setInt(8, userId);

            if (item instanceof LostItem) {

                LostItem lostItem = (LostItem) item;

                ps.setString(9, lostItem.getLastSeenDate());
                ps.setString(10, lostItem.getReward());

                ps.setString(14, lostItem.getSecretHash());
                ps.setString(15, lostItem.getSecretSalt());
                ps.setInt(16, lostItem.getSecretIterations());

            } else {

                ps.setNull(9, java.sql.Types.DATE);
                ps.setNull(10, java.sql.Types.VARCHAR);

                ps.setNull(14, java.sql.Types.VARCHAR);
                ps.setNull(15, java.sql.Types.VARCHAR);
                ps.setNull(16, java.sql.Types.INTEGER);
            }

            if (item instanceof FoundItem) {

                FoundItem foundItem = (FoundItem) item;

                ps.setString(11, foundItem.getFoundDate());
                ps.setString(12, foundItem.getCurrentLocation());
                ps.setBoolean(13, foundItem.isSubmittedToStaff());

            } else {

                ps.setNull(11, java.sql.Types.DATE);
                ps.setNull(12, java.sql.Types.VARCHAR);
                ps.setBoolean(13, false);
            }

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding item: " + e.getMessage());
            return false;
        }
    }

    // VIEW LOST OR FOUND ITEMS
    public void viewItems(String itemType) {

        archiveExpiredItems();

        String query = "SELECT * FROM items "
                + "WHERE item_type = ? "
                + "AND archived = 0 "
                + "AND (expiry_date IS NULL OR expiry_date >= CURDATE()) "
                + "ORDER BY item_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, itemType);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\n-------------------------");
                    System.out.println("Item ID: " + rs.getInt("item_id"));
                    System.out.println("Name: " + rs.getString("item_name"));
                    System.out.println("Description: " + rs.getString("description"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Location: " + rs.getString("location"));
                    System.out.println("Date: " + rs.getString("item_date"));
                    System.out.println("Type: " + rs.getString("item_type"));
                    System.out.println("Status: " + rs.getString("status"));
                    System.out.println("Expiry Date: " + rs.getString("expiry_date"));
                    System.out.println("-------------------------");
                }

                if (!found) {
                    System.out.println("No active reports found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error viewing items: " + e.getMessage());
        }
    }

    // ADMIN: VIEW ALL ITEMS
    public void viewAllItems() {

        archiveExpiredItems();

        String query = "SELECT * FROM items ORDER BY item_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            System.out.println("\n===== ALL LOST AND FOUND REPORTS =====");

            while (rs.next()) {

                found = true;

                System.out.println("\n-------------------------");
                System.out.println("Item ID: " + rs.getInt("item_id"));
                System.out.println("Name: " + rs.getString("item_name"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Location: " + rs.getString("location"));
                System.out.println("Date: " + rs.getString("item_date"));
                System.out.println("Type: " + rs.getString("item_type"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Expiry Date: " + rs.getString("expiry_date"));
                System.out.println("Archived: " + rs.getBoolean("archived"));
                System.out.println("Reported By User ID: " + rs.getInt("user_id"));
                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No reports found!");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing all reports: " + e.getMessage());
        }
    }

    // ADMIN: VIEW ARCHIVED REPORTS
    public void viewArchivedItems() {

        archiveExpiredItems();

        String query = "SELECT * FROM items "
                + "WHERE archived = 1 "
                + "ORDER BY item_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            System.out.println("\n===== ARCHIVED REPORTS =====");

            while (rs.next()) {

                found = true;

                System.out.println("\n-------------------------");
                System.out.println("Item ID: " + rs.getInt("item_id"));
                System.out.println("Name: " + rs.getString("item_name"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Location: " + rs.getString("location"));
                System.out.println("Type: " + rs.getString("item_type"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Expiry Date: " + rs.getString("expiry_date"));
                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No archived reports found!");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing archived reports: " + e.getMessage());
        }
    }

    // SEARCH ITEMS
    public void searchItems(String keyword) {

        archiveExpiredItems();

        String query = "SELECT * FROM items "
                + "WHERE (item_name LIKE ? "
                + "OR category LIKE ? "
                + "OR description LIKE ?) "
                + "AND archived = 0 "
                + "AND (expiry_date IS NULL OR expiry_date >= CURDATE())";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            String searchValue = "%" + keyword + "%";

            ps.setString(1, searchValue);
            ps.setString(2, searchValue);
            ps.setString(3, searchValue);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\n-------------------------");
                    System.out.println("Item ID: " + rs.getInt("item_id"));
                    System.out.println("Name: " + rs.getString("item_name"));
                    System.out.println("Description: " + rs.getString("description"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Location: " + rs.getString("location"));
                    System.out.println("Type: " + rs.getString("item_type"));
                    System.out.println("Status: " + rs.getString("status"));
                    System.out.println("Expiry Date: " + rs.getString("expiry_date"));
                    System.out.println("-------------------------");
                }

                if (!found) {
                    System.out.println("No matching active items found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching items: " + e.getMessage());
        }
    }

    // RENEW EXPIRED REPORT
    public boolean renewItem(int itemId, int userId) {

        String query = "UPDATE items "
                + "SET expiry_date = DATE_ADD(CURDATE(), INTERVAL 30 DAY), "
                + "archived = 0 "
                + "WHERE item_id = ? "
                + "AND user_id = ? "
                + "AND archived = 1 "
                + "AND status = 'OPEN' "
                + "AND expiry_date < CURDATE()";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, itemId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error renewing report: " + e.getMessage());
            return false;
        }
    }

    // UPDATE ITEM STATUS
    public boolean updateItemStatus(int itemId, String status) {

        String query = "UPDATE items SET status = ? WHERE item_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, status);
            ps.setInt(2, itemId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating item status: " + e.getMessage());
            return false;
        }
    }

    // VIEW ADMIN STATISTICS
    public void viewStatistics() {

        archiveExpiredItems();

        String query = "SELECT "
                + "(SELECT COUNT(*) FROM users) AS total_users, "
                + "(SELECT COUNT(*) FROM items) AS total_reports, "
                + "(SELECT COUNT(*) FROM items WHERE item_type = 'LOST') AS lost_reports, "
                + "(SELECT COUNT(*) FROM items WHERE item_type = 'FOUND') AS found_reports, "
                + "(SELECT COUNT(*) FROM items WHERE status = 'OPEN' AND archived = 0) AS open_reports, "
                + "(SELECT COUNT(*) FROM items WHERE status = 'RESOLVED') AS resolved_reports, "
                + "(SELECT COUNT(*) FROM items WHERE archived = 1) AS archived_reports";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("\n===== LOSTLINK STATISTICS =====");

                System.out.println("Total Registered Users: "
                        + rs.getInt("total_users"));

                System.out.println("Total Reports: "
                        + rs.getInt("total_reports"));

                System.out.println("Lost Reports: "
                        + rs.getInt("lost_reports"));

                System.out.println("Found Reports: "
                        + rs.getInt("found_reports"));

                System.out.println("Open Reports: "
                        + rs.getInt("open_reports"));

                System.out.println("Resolved Reports: "
                        + rs.getInt("resolved_reports"));

                System.out.println("Archived Reports: "
                        + rs.getInt("archived_reports"));
            }

        } catch (SQLException e) {
            System.out.println("Error displaying statistics: " + e.getMessage());
        }
    }

    // VERIFY OWNER USING PRIVATE IDENTIFYING DETAIL
    public boolean verifyOwnerSecret(int itemId, String enteredSecret) {

        archiveExpiredItems();

        String query = "SELECT secret_hash, secret_salt, secret_iterations "
                + "FROM items "
                + "WHERE item_id = ? "
                + "AND item_type = 'LOST' "
                + "AND status = 'OPEN' "
                + "AND archived = 0 "
                + "AND (expiry_date IS NULL OR expiry_date >= CURDATE())";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, itemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedHash = rs.getString("secret_hash");
                    String storedSalt = rs.getString("secret_salt");
                    int iterations = rs.getInt("secret_iterations");

                    if (storedHash == null || storedSalt == null
                            || iterations != SecretSecurity.getIterations()) {
                        return false;
                    }

                    return SecretSecurity.verifySecret(
                            enteredSecret,
                            storedHash,
                            storedSalt
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Error verifying owner: " + e.getMessage());
        }

        return false;
    }

    // FIND AND SORT POSSIBLE MATCHING LOST ITEMS
    public void findPotentialMatches(String name, String category,
            String location, String foundDate) {

        archiveExpiredItems();

        String query = "SELECT item_id, item_name, description, "
                + "category, location, item_date "
                + "FROM items "
                + "WHERE item_type = 'LOST' "
                + "AND status = 'OPEN' "
                + "AND archived = 0 "
                + "AND (expiry_date IS NULL OR expiry_date >= CURDATE())";

        ArrayList<String[]> matches = new ArrayList<>();

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int score = 0;

                String lostName = rs.getString("item_name");
                String lostCategory = rs.getString("category");
                String lostLocation = rs.getString("location");
                String lostDate = rs.getString("item_date");

                if (lostName != null && name != null
                        && lostName.equalsIgnoreCase(name)) {
                    score += 40;
                }

                if (lostCategory != null && category != null
                        && lostCategory.equalsIgnoreCase(category)) {
                    score += 30;
                }

                if (lostLocation != null && location != null
                        && lostLocation.equalsIgnoreCase(location)) {
                    score += 20;
                }

                try {
                    java.time.LocalDate date1 =
                            java.time.LocalDate.parse(lostDate);

                    java.time.LocalDate date2 =
                            java.time.LocalDate.parse(foundDate);

                    long days = Math.abs(
                            java.time.temporal.ChronoUnit.DAYS
                                    .between(date1, date2)
                    );

                    if (days <= 7) {
                        score += 10;
                    }

                } catch (Exception e) {
                    // Invalid date receives no points
                }

                if (score >= 50) {

                    String[] match = {
                        String.valueOf(rs.getInt("item_id")),
                        lostName,
                        rs.getString("description"),
                        lostCategory,
                        lostLocation,
                        lostDate,
                        String.valueOf(score)
                    };

                    matches.add(match);
                }
            }

            Collections.sort(matches, new Comparator<String[]>() {
                @Override
                public int compare(String[] a, String[] b) {
                    return Integer.compare(
                            Integer.parseInt(b[6]),
                            Integer.parseInt(a[6])
                    );
                }
            });

            System.out.println("\n===== POSSIBLE MATCHING ITEMS =====");

            if (matches.isEmpty()) {

                System.out.println("No possible matching items found.");

            } else {

                for (String[] match : matches) {

                    System.out.println("\n-------------------------");
                    System.out.println("Item ID: " + match[0]);
                    System.out.println("Item Name: " + match[1]);
                    System.out.println("Description: " + match[2]);
                    System.out.println("Category: " + match[3]);
                    System.out.println("Location: " + match[4]);
                    System.out.println("Date: " + match[5]);
                    System.out.println("Matching Score: " + match[6] + "%");
                    System.out.println("-------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error finding matching items: " + e.getMessage());
        }
    }
}
