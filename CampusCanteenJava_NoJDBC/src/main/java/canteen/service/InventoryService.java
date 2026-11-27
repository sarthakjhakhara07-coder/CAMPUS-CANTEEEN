package canteen.service;

import canteen.app.*;
import canteen.model.*;
import canteen.util.*;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {
    private final FoodMenu menu;
    private final Map<Integer, Integer> stockMap = new HashMap<>();
    public InventoryService(FoodMenu menu) { this.menu = menu; }
    public void updateStock(int foodId, int newStock) {
        FoodItem item = menu.findById(foodId);
        if (item == null || newStock < 0) {
            System.out.println("Invalid food ID or stock value.");
            return;
        }
        item.setStock(newStock);
        stockMap.put(foodId, newStock);
        System.out.println("Stock updated. Current stock: " + stockMap.get(foodId));
        if (newStock <= 5) System.out.println("Low stock alert for " + item.getName() + "!");
    }
}
