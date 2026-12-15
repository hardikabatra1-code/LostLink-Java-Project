
package recovery;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecoveryDAO {

    // Save the secret verification details for a lost item
    public boolean saveSecret(int lostItemId, VerificationService.Hash h)
            throws SQLException {

        String q = "INSERT INTO item_verification "
                + "(lost_item_id, secret_salt, secret_hash, failed_attempts, locked_until) "
                + "VALUES (?, ?, ?, 0, NULL)";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {

            p.setInt(1, lostItemId);
            p.setBytes(2, h.getSalt());
            p.setBytes(3, h.getHash());

            return p.executeUpdate() == 1;
        }
    }

    // Verify the secret entered by the user
    public boolean verifySecret(int lostItemId, char[] secret,
                                VerificationService verifier) throws Exception {

        String q = "SELECT secret_salt, secret_hash, failed_attempts, locked_until "
                + "FROM item_verification WHERE lost_item_id=?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {

            p.setInt(1, lostItemId);

            try (ResultSet r = p.executeQuery()) {

                if (!r.next()) {
                    return false;
                }

                Timestamp lock = r.getTimestamp("locked_until");

                if (lock != null &&
                    lock.after(new Timestamp(System.currentTimeMillis()))) {
                    return false;
                }

                boolean ok = verifier.verify(
                        secret,
                        r.getBytes("secret_salt"),
                        r.getBytes("secret_hash")
                );

                if (ok) {

                    try (PreparedStatement u = c.prepareStatement(
                            "UPDATE item_verification SET failed_attempts=0, "
                            + "locked_until=NULL WHERE lost_item_id=?")) {

                        u.setInt(1, lostItemId);
                        u.executeUpdate();
                    }

                    return true;
                }

                int attempts = r.getInt("failed_attempts") + 1;

                Timestamp until = attempts >= 5
                        ? new Timestamp(System.currentTimeMillis()
                        + 15L * 60L * 1000L)
                        : null;

                try (PreparedStatement u = c.prepareStatement(
                        "UPDATE item_verification SET failed_attempts=?, "
                        + "locked_until=? WHERE lost_item_id=?")) {

                    u.setInt(1, attempts);
                    u.setTimestamp(2, until);
                    u.setInt(3, lostItemId);
                    u.executeUpdate();
                }

                return false;
            }
        }
    }

    // Create a new recovery request
    public int createRequest(int lostId, int foundId, int userId)
            throws SQLException {

        String q = "INSERT INTO recovery_requests "
                + "(lost_item_id, found_item_id, requester_user_id, status) "
                + "VALUES (?, ?, ?, 'PENDING')";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(
                     q, Statement.RETURN_GENERATED_KEYS)) {

            p.setInt(1, lostId);
            p.setInt(2, foundId);
            p.setInt(3, userId);

            p.executeUpdate();

            try (ResultSet r = p.getGeneratedKeys()) {
                return r.next() ? r.getInt(1) : -1;
            }
        }
    }

    // Update recovery request status
    // If status becomes COMPLETED, both associated items become RESOLVED
    public boolean updateStatus(int requestId, String status)
            throws SQLException {

        String selectQuery =
                "SELECT lost_item_id, found_item_id "
                + "FROM recovery_requests WHERE request_id = ? FOR UPDATE";

        String requestQuery =
                "UPDATE recovery_requests SET status = ? WHERE request_id = ?";

        String itemQuery =
                "UPDATE items SET status = 'RESOLVED' "
                + "WHERE item_id IN (?, ?)";

        try (Connection c = DatabaseConnection.getConnection()) {

            c.setAutoCommit(false);

            try {

                int lostId;
                int foundId;

                // Get the associated lost and found item IDs
                try (PreparedStatement p = c.prepareStatement(selectQuery)) {

                    p.setInt(1, requestId);

                    try (ResultSet r = p.executeQuery()) {

                        if (!r.next()) {
                            c.rollback();
                            return false;
                        }

                        lostId = r.getInt("lost_item_id");
                        foundId = r.getInt("found_item_id");
                    }
                }

                // Update recovery request status
                try (PreparedStatement p = c.prepareStatement(requestQuery)) {

                    p.setString(1, status);
                    p.setInt(2, requestId);

                    if (p.executeUpdate() != 1) {
                        c.rollback();
                        return false;
                    }
                }

                // Resolve both items when recovery is completed
                if ("COMPLETED".equalsIgnoreCase(status)) {

                    try (PreparedStatement p = c.prepareStatement(itemQuery)) {

                        p.setInt(1, lostId);
                        p.setInt(2, foundId);

                        if (p.executeUpdate() != 2) {
                            throw new SQLException(
                                    "Could not resolve both associated items."
                            );
                        }
                    }
                }

                c.commit();
                return true;

            } catch (SQLException e) {

                c.rollback();
                throw e;
            }
        }
    }

    // Retrieve all recovery requests for Staff
    public List<RecoveryRequest> getAllRequests() throws SQLException {

        List<RecoveryRequest> requests = new ArrayList<>();

        String q = "SELECT request_id, lost_item_id, found_item_id, "
                + "requester_user_id, status FROM recovery_requests "
                + "ORDER BY request_id DESC";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {

                RecoveryRequest request = new RecoveryRequest(
                        r.getInt("request_id"),
                        r.getInt("lost_item_id"),
                        r.getInt("found_item_id"),
                        r.getInt("requester_user_id"),
                        r.getString("status")
                );

                requests.add(request);
            }
        }

        return requests;
    }
}
