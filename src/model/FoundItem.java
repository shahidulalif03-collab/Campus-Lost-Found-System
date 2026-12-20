package model;

public class FoundItem extends Item {
    public FoundItem(String id, String name, String category,
                     String location, String date, String status) {
        super(id, name, category, location, date, status);
    }

   
    public String getType() {
        return "Found";
    }
}
