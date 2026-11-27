package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class FoodItem {
    private final int id;
    private String name;
    private String category;
    private double price;
    private int stock;

    public FoodItem(int id, String name, String category, double price, int stock) {
        if (id <= 0 || name == null || name.isBlank() || category == null || category.isBlank()
                || price < 0 || stock < 0) throw new IllegalArgumentException("Invalid food details.");
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative.");
        this.price = price;
    }
    public int getStock() { return stock; }
    public boolean isAvailable() { return stock > 0; }
    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock cannot be negative.");
        this.stock = stock;
    }
    public void reduceStock(int quantity) {
        if (quantity <= 0 || quantity > stock) throw new IllegalArgumentException("Not enough stock.");
        stock -= quantity;
    }
    public String toString() {
        return id + " | " + name + " | " + category + " | Rs." + price + " | Stock: " + stock;
    }
}
