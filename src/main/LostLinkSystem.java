
package main;

import java.util.Scanner;
import java.util.List;

import user.User;
import user.UserService;
import item.ItemService;
import matching.MatchResult;
import matching.MatchingEngine;
import recovery.RecoveryService;
import recovery.RecoveryRequest;

public class LostLinkSystem {

    private Scanner scanner = new Scanner(System.in);
    private UserService userService = new UserService();
    private ItemService itemService = new ItemService();
    private MatchingEngine matchingEngine = new MatchingEngine();
    private RecoveryService recoveryService = new RecoveryService();

    // MAIN MENU
    public void start() {

        int choice;

        System.out.println("==============================");
        System.out.println("       WELCOME TO LOSTLINK");
        System.out.println("==============================");

        do {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        register();
                        break;

                    case 2:
                        login();
                        break;

                    case 3:
                        System.out.println("Thank you for using LostLink!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
            }

        } while (choice != 3);
    }

    // USER REGISTRATION
    private void register() {

        System.out.println("\n--- USER REGISTRATION ---");

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter role (STUDENT/STAFF/ADMIN): ");
        String role = scanner.nextLine();

        userService.registerUser(name, email, password, role);
    }

    // USER LOGIN
    private void login() {

        System.out.println("\n--- USER LOGIN ---");

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        boolean success = userService.loginUser(email, password);

        if (success) {

            User user = userService.getCurrentUser();

            System.out.println("\nWelcome, " + user.getName() + "!");
            System.out.println("Your role: " + user.getRole());

            switch (user.getRole().toUpperCase()) {

                // STUDENT DASHBOARD
                case "STUDENT":

                    int studentChoice;

                    do {
                        System.out.println("\n===== STUDENT DASHBOARD =====");
                        System.out.println("1. Report Lost Item");
                        System.out.println("2. Report Found Item");
                        System.out.println("3. Search Items");
                        System.out.println("4. Find Matches / Request Recovery");
                        System.out.println("5. Verify Item Ownership");
                        System.out.println("6. Renew Expired Item");
                        System.out.println("7. Logout");

                        System.out.print("Enter your choice: ");

                        try {
                            studentChoice = Integer.parseInt(scanner.nextLine());

                            switch (studentChoice) {

                                case 1:
                                    reportLostItem();
                                    break;

                                case 2:
                                    reportFoundItem();
                                    break;

                                case 3:
                                    System.out.print("Enter item name, category or description to search: ");
                                    String keyword = scanner.nextLine();
                                    itemService.searchItems(keyword);
                                    break;

                                case 4:
                                    findMatchesAndRequestRecovery();
                                    break;

                                case 5:
                                    verifyItemOwnership();
                                    break;

                                case 6:
                                    renewExpiredItem(user);
                                    break;

                                case 7:
                                    System.out.println("Logging out...");
                                    break;

                                default:
                                    System.out.println("Invalid choice! Try again.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                            studentChoice = 0;
                        }

                    } while (studentChoice != 7);

                    break;

                // STAFF DASHBOARD
                case "STAFF":

                    int staffChoice;

                    do {
                        System.out.println("\n===== STAFF DASHBOARD =====");
                        System.out.println("1. View Lost Reports");
                        System.out.println("2. View Found Reports");
                        System.out.println("3. Manage Reports");
                        System.out.println("4. View Recovery Requests");
                        System.out.println("5. Update Recovery Request Status");
                        System.out.println("6. Logout");

                        System.out.print("Enter your choice: ");

                        try {
                            staffChoice = Integer.parseInt(scanner.nextLine());

                            switch (staffChoice) {

                                case 1:
                                    System.out.println("\n===== ALL LOST REPORTS =====");
                                    itemService.viewLostItems();
                                    break;

                                case 2:
                                    System.out.println("\n===== ALL FOUND REPORTS =====");
                                    itemService.viewFoundItems();
                                    break;

                                case 3:
                                    manageReports();
                                    break;

                                case 4:
                                    viewRecoveryRequests();
                                    break;

                                case 5:
                                    updateRecoveryRequestStatus();
                                    break;

                                case 6:
                                    System.out.println("Logging out...");
                                    break;

                                default:
                                    System.out.println("Invalid choice! Try again.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                            staffChoice = 0;
                        }

                    } while (staffChoice != 6);

                    break;

                // ADMIN DASHBOARD
                case "ADMIN":

                    int adminChoice;

                    do {
                        System.out.println("\n===== ADMIN DASHBOARD =====");
                        System.out.println("1. Manage Users");
                        System.out.println("2. Manage All Reports");
                        System.out.println("3. View Statistics");
                        System.out.println("4. View Archived Reports");
                        System.out.println("5. Logout");

                        System.out.print("Enter your choice: ");

                        try {
                            adminChoice = Integer.parseInt(scanner.nextLine());

                            switch (adminChoice) {

                                case 1:
                                    userService.viewAllUsers();
                                    break;

                                case 2:
                                    itemService.viewAllItems();
                                    break;

                                case 3:
                                    itemService.viewStatistics();
                                    break;

                                case 4:
                                    itemService.viewArchivedItems();
                                    break;

                                case 5:
                                    System.out.println("Logging out...");
                                    break;

                                default:
                                    System.out.println("Invalid choice! Try again.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                            adminChoice = 0;
                        }

                    } while (adminChoice != 5);

                    break;

                default:
                    System.out.println("Unknown user role!");
            }

            userService.logout();
        }
    }

    // REPORT LOST ITEM
    private void reportLostItem() {

        System.out.println("\n===== REPORT LOST ITEM =====");

        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.print("Enter item color: ");
        String color = scanner.nextLine();

        System.out.print("Enter location where item was lost: ");
        String location = scanner.nextLine();

        System.out.print("Enter item date (YYYY-MM-DD): ");
        String itemDate = scanner.nextLine();

        System.out.print("Enter last seen date (YYYY-MM-DD): ");
        String lastSeenDate = scanner.nextLine();

        System.out.print("Enter reward (or press Enter for no reward): ");
        String reward = scanner.nextLine();

        System.out.print("Set a private verification detail (minimum 4 characters; do not reuse a password): ");
        char[] verificationDetail = scanner.nextLine().toCharArray();

        if (verificationDetail.length < 4) {
            System.out.println("Verification detail must be at least 4 characters.");
            java.util.Arrays.fill(verificationDetail, '\0');
            return;
        }

        User user = userService.getCurrentUser();

        itemService.reportLostItemWithVerification(
                name, description, category, color, location,
                itemDate, lastSeenDate, reward,
                user.getUserId(), verificationDetail
        );

        java.util.Arrays.fill(verificationDetail, '\0');
    }

    // REPORT FOUND ITEM
    private void reportFoundItem() {

        System.out.println("\n===== REPORT FOUND ITEM =====");

        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.print("Enter item color: ");
        String color = scanner.nextLine();

        System.out.print("Enter location where item was found: ");
        String location = scanner.nextLine();

        System.out.print("Enter item date (YYYY-MM-DD): ");
        String itemDate = scanner.nextLine();

        System.out.print("Enter found date (YYYY-MM-DD): ");
        String foundDate = scanner.nextLine();

        System.out.print("Enter current location of item: ");
        String currentLocation = scanner.nextLine();

        User user = userService.getCurrentUser();

        itemService.reportFoundItem(
                name, description, category, color, location,
                itemDate, foundDate, currentLocation,
                user.getUserId()
        );
    }

    // MATCH LOST ITEM AND START OWNER-VERIFIED RECOVERY
    private void findMatchesAndRequestRecovery() {

        try {
            User current = userService.getCurrentUser();

            System.out.print("Enter your lost item ID: ");
            int lostId = Integer.parseInt(scanner.nextLine());

            List<MatchResult> matches =
                    matchingEngine.findMatches(lostId);

            if (matches.isEmpty()) {
                System.out.println("No matches met the 50% threshold.");
                return;
            }

            System.out.println("\n===== POSSIBLE MATCHES (highest score first) =====");

            for (MatchResult match : matches) {
                System.out.println(
                        "Found item ID: " + match.getFoundItemId()
                        + " | Similarity: " + match.getMatchScore() + "%"
                );
            }

            System.out.print("Enter the found item ID to request recovery (0 to cancel): ");
            int foundId = Integer.parseInt(scanner.nextLine());

            if (foundId == 0) {
                return;
            }

            System.out.print("Enter the private verification detail you set when reporting the lost item: ");
            char[] secret = scanner.nextLine().toCharArray();

            int requestId = recoveryService.requestRecovery(
                    lostId, foundId, current.getUserId(), secret
            );

            java.util.Arrays.fill(secret, '\0');

            if (requestId > 0) {
                System.out.println(
                        "Recovery request submitted. Request ID: "
                        + requestId + " (PENDING)"
                );
            } else {
                System.out.println(
                        "Request not created. Check item ownership, match ID, "
                        + "and verification detail; repeated failures may "
                        + "temporarily lock verification."
                );
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric item ID.");

        } catch (Exception e) {
            System.out.println(
                    "Matching is currently unavailable. Check the database migration and connection."
            );
        }
    }

    // VERIFY ITEM OWNERSHIP
    private void verifyItemOwnership() {

        System.out.println("\n===== VERIFY ITEM OWNERSHIP =====");

        try {
            System.out.print("Enter Item ID: ");
            int itemId = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the private identifying detail: ");
            String secret = scanner.nextLine();

            if (secret.trim().isEmpty()) {
                System.out.println("Private detail cannot be empty!");
                return;
            }

            itemService.verifyItemOwner(itemId, secret);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric Item ID.");
        }
    }

    // MANAGE REPORTS
    private void manageReports() {

        System.out.println("\n===== MANAGE REPORTS =====");

        try {
            System.out.print("Enter Item ID: ");
            int itemId = Integer.parseInt(scanner.nextLine());

            System.out.println("1. Mark as OPEN");
            System.out.println("2. Mark as RESOLVED");

            System.out.print("Enter your choice: ");
            int statusChoice = Integer.parseInt(scanner.nextLine());

            String status;

            if (statusChoice == 1) {
                status = "OPEN";

            } else if (statusChoice == 2) {
                status = "RESOLVED";

            } else {
                System.out.println("Invalid choice!");
                return;
            }

            itemService.updateItemStatus(itemId, status);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values.");
        }
    }

    // RENEW EXPIRED ITEM
    private void renewExpiredItem(User user) {

        System.out.println("\n===== RENEW EXPIRED ITEM =====");

        try {
            System.out.print("Enter your expired Item ID: ");

            int itemId = Integer.parseInt(scanner.nextLine());

            itemService.renewItem(itemId, user.getUserId());

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric Item ID.");
        }
    }

    // VIEW ALL RECOVERY REQUESTS
    private void viewRecoveryRequests() {

        System.out.println("\n===== ALL RECOVERY REQUESTS =====");

        List<RecoveryRequest> requests =
                recoveryService.getAllRecoveryRequests();

        if (requests.isEmpty()) {
            System.out.println("No recovery requests found.");
            return;
        }

        System.out.println("---------------------------------------------");

        for (RecoveryRequest request : requests) {

            System.out.println("Request ID: " + request.getRequestId());
            System.out.println("Lost Item ID: " + request.getLostItemId());
            System.out.println("Found Item ID: " + request.getFoundItemId());
            System.out.println("Requester User ID: " + request.getRequesterUserId());
            System.out.println("Status: " + request.getStatus());

            System.out.println("---------------------------------------------");
        }
    }

    // UPDATE RECOVERY REQUEST STATUS
    private void updateRecoveryRequestStatus() {

        System.out.println("\n===== UPDATE RECOVERY REQUEST STATUS =====");

        try {
            System.out.print("Enter Recovery Request ID: ");

            int requestId = Integer.parseInt(scanner.nextLine());

            System.out.println("\nSelect New Status:");
            System.out.println("1. VERIFIED");
            System.out.println("2. REJECTED");
            System.out.println("3. COMPLETED");
            System.out.println("4. CANCELLED");

            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            String status;

            switch (choice) {

                case 1:
                    status = RecoveryRequest.VERIFIED;
                    break;

                case 2:
                    status = RecoveryRequest.REJECTED;
                    break;

                case 3:
                    status = RecoveryRequest.COMPLETED;
                    break;

                case 4:
                    status = RecoveryRequest.CANCELLED;
                    break;

                default:
                    System.out.println("Invalid status choice!");
                    return;
            }

            boolean updated =
                    recoveryService.updateRequestStatus(requestId, status);

            if (updated) {
                System.out.println(
                        "Recovery request status updated successfully to "
                        + status + "!"
                );
            } else {
                System.out.println(
                        "Could not update request. Check the Request ID."
                );
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values.");
        }
    }
}
