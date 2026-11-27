package canteen.service;

import canteen.app.*;
import canteen.model.*;
import canteen.util.*;

import java.util.ArrayList;
import java.util.List;

public class FoodMenu {
    private final List<FoodItem> items = new ArrayList<>();

    public void addFood(FoodItem item) {
        if (findById(item.getId()) != null) throw new IllegalArgumentException("Food ID already exists.");
        items.add(item);
    }

    public FoodItem findById(int id) {
        for (FoodItem item : items) if (item.getId() == id) return item;
        return null;
    }

    public boolean updatePrice(int id, double price) {
        FoodItem item = findById(id);
        if (item == null || price < 0) return false;
        item.setPrice(price);
        return true;
    }

    public boolean deleteFood(int id) {
        return items.removeIf(item -> item.getId() == id);
    }

    public void searchByName(String keyword) {
        boolean found = false;
        for (FoodItem item : items) {
            if (item.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(item);
                found = true;
            }
        }
        if (!found) System.out.println("No matching food item found.");
    }

    public void showCategory(String category) {
        boolean found = false;
        for (FoodItem item : items) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                System.out.println(item);
                found = true;
            }
        }
        if (!found) System.out.println("No items in this category.");
    }

    public void displayMenu() {
        System.out.println("\nID | FOOD | CATEGORY | PRICE | STOCK");
        for (FoodItem item : items) System.out.println(item);
    }

    public List<FoodItem> getItems() { return items; }
}
