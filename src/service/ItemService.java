package service;

import java.util.ArrayList;
import model.Item;

public class ItemService {
    private final ArrayList<Item> items = new ArrayList<>();

    public boolean addItem(Item item) {
        if (searchItem(item.getItemId()) != null) {
            return false;
        }
        items.add(item);
        return true;
    }

    public Item searchItem(String id) {
        for (Item item : items) {
            if (item.getItemId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<Item> getAllItems() {
        return items;
    }

    public boolean updateItem(String id, String name, String category,
                              String location, String date, String status) {
        Item item = searchItem(id);
        if (item == null) return false;

        item.setItemName(name);
        item.setCategory(category);
        item.setLocation(location);
        item.setDate(date);
        item.setStatus(status);
        return true;
    }

    public boolean deleteItem(String id) {
        Item item = searchItem(id);
        if (item == null) return false;
        items.remove(item);
        return true;
    }
}
