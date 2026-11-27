package canteen.service;

import canteen.app.*;
import canteen.model.*;
import canteen.util.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private final List<CanteenOrder> orders = new ArrayList<>();
    private int nextToken = 1001;
    private final FileHandler fileHandler = new FileHandler();

    public CanteenOrder placeOrder(Student student, Cart cart) {
        CanteenOrder order = new CanteenOrder(student.getStudentId(), cart, nextToken++);
        orders.add(order);
        fileHandler.saveReceipt(order);
        cart.clear();
        return order;
    }

    public CanteenOrder findByToken(int token) {
        for (CanteenOrder order : orders)
            if (order.getToken().getNumber() == token) return order;
        return null;
    }

    public boolean cancelOrder(int token, String studentId) {
        CanteenOrder order = findByToken(token);
        if (order == null || !order.getStudentId().equalsIgnoreCase(studentId)) return false;
        return order.cancel();
    }

    public List<CanteenOrder> getOrders() { return orders; }

    public void displayAllOrders() {
        if (orders.isEmpty()) { System.out.println("No orders yet."); return; }
        for (CanteenOrder order : orders) System.out.println(order);
    }

    public void displayStudentOrders(String studentId) {
        boolean found = false;
        for (CanteenOrder order : orders) {
            if (order.getStudentId().equalsIgnoreCase(studentId)) {
                System.out.println(order);
                found = true;
            }
        }
        if (!found) System.out.println("No order history found.");
    }

    public void printPopularItems() {
        Map<String, Integer> counts = new HashMap<>();
        for (CanteenOrder order : orders) {
            if (order.getStatus() == OrderStatus.CANCELLED) continue;
            for (OrderItem item : order.getItems()) {
                String line = item.toString();
                String name = line.substring(0, line.indexOf(" x "));
                int quantity = Integer.parseInt(line.substring(line.indexOf(" x ") + 3, line.indexOf(" = ")));
                counts.put(name, counts.getOrDefault(name, 0) + quantity);
            }
        }
        if (counts.isEmpty()) { System.out.println("No completed order data yet."); return; }
        String best = "";
        int max = 0;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > max) { best = entry.getKey(); max = entry.getValue(); }
        }
        System.out.println("Most ordered item: " + best + " (" + max + " units)");
    }
}
