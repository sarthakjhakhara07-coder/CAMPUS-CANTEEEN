package canteen.service;

import canteen.app.*;
import canteen.model.*;
import canteen.util.*;

public class SalesReportService {
    private final OrderService orderService;
    public SalesReportService(OrderService orderService) { this.orderService = orderService; }

    public void printDailySummary() {
        int count = 0;
        int cancelled = 0;
        double total = 0;
        for (CanteenOrder order : orderService.getOrders()) {
            if (order.getStatus() == OrderStatus.CANCELLED) cancelled++;
            else {
                count++;
                total += order.getTotal();
            }
        }
        System.out.println("\n===== SALES SUMMARY =====");
        System.out.println("Active orders: " + count);
        System.out.println("Cancelled orders: " + cancelled);
        System.out.println("Total sales: Rs." + total);
        orderService.printPopularItems();
    }
}
