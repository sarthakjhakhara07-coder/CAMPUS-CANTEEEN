package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class CartItem {
    private final FoodItem food;
    private int quantity;
    public CartItem(FoodItem food, int quantity) { this.food = food; setQuantity(quantity); }
    public FoodItem getFood() { return food; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        this.quantity = quantity;
    }
    public double getSubtotal() { return food.getPrice() * quantity; }
    public String toString() { return food.getName() + " x " + quantity + " = Rs." + getSubtotal(); }
}
