
package item;

public class LostItem extends Item {

    private String lastSeenDate;
    private String reward;

    private String secretHash;
    private String secretSalt;
    private int secretIterations;

    // Constructor for LostItem with owner verification
    public LostItem(int itemId, String itemName, String description,
                    String category, String location, String itemDate,
                    String status, String lastSeenDate, String reward,
                    String secretHash, String secretSalt,
                    int secretIterations) {

        super(itemId, itemName, description, category,
              null, location, itemDate, status);

        this.lastSeenDate = lastSeenDate;
        this.reward = reward;

        this.secretHash = secretHash;
        this.secretSalt = secretSalt;
        this.secretIterations = secretIterations;
    }

    // Constructor with color support
    public LostItem(int itemId, String itemName, String description,
                    String category, String color, String location,
                    String itemDate, String status,
                    String lastSeenDate, String reward) {

        super(itemId, itemName, description, category,
              color, location, itemDate, status);

        this.lastSeenDate = lastSeenDate;
        this.reward = reward;
    }

    public String getLastSeenDate() {
        return lastSeenDate;
    }

    public String getReward() {
        return reward;
    }

    public String getSecretHash() {
        return secretHash;
    }

    public String getSecretSalt() {
        return secretSalt;
    }

    public int getSecretIterations() {
        return secretIterations;
    }
}
