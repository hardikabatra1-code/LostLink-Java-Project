
package recovery;

import matching.MatchingDAO;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class RecoveryService {

    private final RecoveryDAO recoveryDAO = new RecoveryDAO();
    private final MatchingDAO matchingDAO = new MatchingDAO();
    private final VerificationService verificationService = new VerificationService();

    public boolean storeLostItemSecret(int lostItemId, char[] secret) {
        try {
            return recoveryDAO.saveSecret(
                lostItemId,
                verificationService.hashSecret(secret)
            );
        } catch (Exception e) {
            System.err.println("Could not save verification detail securely.");
            return false;
        }
    }

    public boolean verifyLostItemSecret(int lostItemId, char[] secret) {
        try {
            return recoveryDAO.verifySecret(
                lostItemId,
                secret,
                verificationService
            );
        } catch (Exception e) {
            System.err.println("Could not verify ownership.");
            return false;
        }
    }

    public int requestRecovery(int lostId, int foundId,
                               int currentUserId, char[] secret) {
        try {
            int owner = matchingDAO.findOwnerId(lostId);

            if (owner != currentUserId) return -1;
            if (!matchingDAO.isOpenFoundItem(foundId)) return -1;
            if (!matchingDAO.isEligibleMatch(lostId, foundId)) return -1;
            if (!recoveryDAO.verifySecret(
                    lostId, secret, verificationService)) return -1;

            return recoveryDAO.createRequest(
                    lostId, foundId, currentUserId);

        } catch (Exception e) {
            System.err.println("Could not create recovery request.");
            return -1;
        }
    }

    public boolean updateRequestStatus(int requestId, String status) {

        if (!RecoveryRequest.PENDING.equals(status)
                && !RecoveryRequest.VERIFIED.equals(status)
                && !RecoveryRequest.REJECTED.equals(status)
                && !RecoveryRequest.COMPLETED.equals(status)
                && !RecoveryRequest.CANCELLED.equals(status)) {
            return false;
        }

        try {
            return recoveryDAO.updateStatus(requestId, status);
        } catch (SQLException e) {
            return false;
        }
    }

    // Retrieve all recovery requests
    public List<RecoveryRequest> getAllRecoveryRequests() {
        try {
            return recoveryDAO.getAllRequests();
        } catch (SQLException e) {
            System.err.println("Could not retrieve recovery requests.");
            return new ArrayList<>();
        }
    }
}
