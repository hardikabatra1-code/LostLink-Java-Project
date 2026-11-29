package item;

public class Item {
    private int itemId;
    private String itemName, description, category, color, location, itemDate, status;

    public Item(int itemId, String itemName, String description, String category,
                String location, String itemDate, String status) {
        this(itemId, itemName, description, category, null, location, itemDate, status);
    }

    public Item(int itemId, String itemName, String description, String category,
                String color, String location, String itemDate, String status) {
        this.itemId=itemId; this.itemName=itemName; this.description=description;
        this.category=category; this.color=color; this.location=location;
        this.itemDate=itemDate; this.status=status;
    }
    public int getItemId(){ return itemId; }
    public String getItemName(){ return itemName; }
    public String getDescription(){ return description; }
    public String getCategory(){ return category; }
    public String getColor(){ return color; }
    public String getLocation(){ return location; }
    public String getItemDate(){ return itemDate; }
    public String getStatus(){ return status; }
}
