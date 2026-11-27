package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class OrderItem {
    private final String foodName;
    private final int quantity;
    private final double unitPrice;

    public OrderItem(String foodName, int quantity, double unitPrice) {
        this.foodName = foodName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getFoodName() { return foodName; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getSubtotal() { return quantity * unitPrice; }

    public String toString() {
        return foodName + " x " + quantity + " = Rs." + getSubtotal();
    }
}
