package item;

public class FoundItem extends Item {
    private String foundDate, currentLocation;
    private boolean submittedToStaff;
    public FoundItem(int itemId,String itemName,String description,String category,String location,
                     String itemDate,String status,String foundDate,String currentLocation,boolean submittedToStaff) {
        this(itemId,itemName,description,category,null,location,itemDate,status,foundDate,currentLocation,submittedToStaff);
    }
    public FoundItem(int itemId,String itemName,String description,String category,String color,String location,
                     String itemDate,String status,String foundDate,String currentLocation,boolean submittedToStaff) {
        super(itemId,itemName,description,category,color,location,itemDate,status);
        this.foundDate=foundDate; this.currentLocation=currentLocation; this.submittedToStaff=submittedToStaff;
    }
    public String getFoundDate(){ return foundDate; }
    public String getCurrentLocation(){ return currentLocation; }
    public boolean isSubmittedToStaff(){ return submittedToStaff; }
}
