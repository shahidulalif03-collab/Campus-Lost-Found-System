package model;

public abstract class Item {
    private String itemId;
    private String itemName;
    private String category;
    private String location;
    private String date;
    private String status;

    public Item(String itemId, String itemName, String category,
                String location, String date, String status) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.location = location;
        this.date = date;
        this.status = status;
    }

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getDate() { return date; }
    public String getStatus() { return status; }

    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setCategory(String category) { this.category = category; }
    public void setLocation(String location) { this.location = location; }
    public void setDate(String date) { this.date = date; }
    public void setStatus(String status) { this.status = status; }

    public abstract String getType();
}
