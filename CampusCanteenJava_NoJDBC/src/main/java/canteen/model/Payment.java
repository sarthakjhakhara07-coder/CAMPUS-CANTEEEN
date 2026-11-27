package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class Payment {
    private final double amount;
    private final String method;
    private final boolean paid;
    public Payment(double amount, String method) {
        this.amount = amount;
        this.method = method;
        this.paid = true; // Demo project: payment is simulated, no real money is transferred.
    }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }
    public boolean isPaid() { return paid; }
}
