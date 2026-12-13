
package item;

public class LostItem extends Item {

    private String lastSeenDate;
    private String reward;

    private String secretHash;
    private String secretSalt;
    private int secretIterations;

    public LostItem(int itemId, String itemName, String description,
                    String category, String location, String itemDate,
                    String status, String lastSeenDate, String reward,
                    String secretHash, String secretSalt,
                    int secretIterations) {

        super(itemId, itemName, description, category,
              location, itemDate, status);

        this.lastSeenDate = lastSeenDate;
        this.reward = reward;

        this.secretHash = secretHash;
        this.secretSalt = secretSalt;
        this.secretIterations = secretIterations;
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
