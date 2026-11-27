package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CanteenOrder {
    private final String studentId;
    private final List<OrderItem> items = new ArrayList<>();
    private final Token token;
    private final LocalDateTime createdAt = LocalDateTime.now();
    private final Payment payment;
    private OrderStatus status = OrderStatus.PENDING;

    public CanteenOrder(String studentId, Cart cart, int tokenNumber) {
        this.studentId = studentId;
        for (CartItem item : cart.getItems()) {
            item.getFood().reduceStock(item.getQuantity());
            items.add(new OrderItem(item.getFood().getName(), item.getQuantity(), item.getFood().getPrice()));
        }
        this.token = new Token(tokenNumber);
        this.payment = new Payment(cart.getTotal(), "Cash");
    }
    public String getStudentId() { return studentId; }
    public List<OrderItem> getItems() { return items; }
    public Token getToken() { return token; }
    public Payment getPayment() { return payment; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public double getTotal() { return payment.getAmount(); }
    public boolean cancel() {
        if (status == OrderStatus.PREPARING || status == OrderStatus.READY
                || status == OrderStatus.COMPLETED || status == OrderStatus.CANCELLED) return false;
        status = OrderStatus.CANCELLED;
        return true;
    }
    public String toString() {
        return "Token " + token.getNumber() + " | Student " + studentId + " | Rs." + getTotal()
                + " | " + status + " | " + createdAt;
    }
}
