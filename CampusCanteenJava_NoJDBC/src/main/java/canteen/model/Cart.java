package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(FoodItem food, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        int alreadyAdded = 0;
        for (CartItem item : items) {
            if (item.getFood().getId() == food.getId()) alreadyAdded = item.getQuantity();
        }
        if (alreadyAdded + quantity > food.getStock())
            throw new IllegalArgumentException("Requested quantity exceeds available stock.");
        if (alreadyAdded > 0) {
            for (CartItem item : items) {
                if (item.getFood().getId() == food.getId()) {
                    item.setQuantity(alreadyAdded + quantity);
                    return;
                }
            }
        }
        items.add(new CartItem(food, quantity));
    }

    public boolean removeItem(int foodId) {
        return items.removeIf(item -> item.getFood().getId() == foodId);
    }

    public List<CartItem> getItems() { return items; }
    public boolean isEmpty() { return items.isEmpty(); }

    public double getTotal() {
        double total = 0;
        for (CartItem item : items) total += item.getSubtotal();
        return total;
    }

    public void displayCart() {
        if (isEmpty()) { System.out.println("Cart is empty."); return; }
        for (CartItem item : items) System.out.println(item);
        System.out.println("Total: Rs." + getTotal());
    }

    public void clear() { items.clear(); }
}
