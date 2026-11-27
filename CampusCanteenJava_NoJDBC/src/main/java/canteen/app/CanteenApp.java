package canteen.app;

import canteen.model.*;
import canteen.service.*;
import canteen.util.*;

public class CanteenApp {
    private final InputHelper input = new InputHelper();
    private final FoodMenu menu = new FoodMenu();
    private final AuthService auth = new AuthService();
    private final OrderService orders = new OrderService();
    private final InventoryService inventory = new InventoryService(menu);
    private final SalesReportService reports = new SalesReportService(orders);
    private final OrderQueueService orderQueue;

    public CanteenApp() {
        orderQueue = new OrderQueueService();
        menu.addFood(new FoodItem(1, "Veg Sandwich", "Snacks", 60, 20));
        menu.addFood(new FoodItem(2, "Masala Dosa", "Meals", 90, 15));
        menu.addFood(new FoodItem(3, "Cold Coffee", "Drinks", 50, 25));
        menu.addFood(new FoodItem(4, "Paneer Roll", "Snacks", 80, 12));
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== CAMPUS CANTEEN =====");
            System.out.println("1. Student Registration");
            System.out.println("2. Student Login");
            System.out.println("3. Admin Login");
            System.out.println("4. View Food Menu");
            System.out.println("5. Exit");
            int choice = input.readInt("Choose: ");
            switch (choice) {
                case 1 -> registerStudent();
                case 2 -> studentLogin();
                case 3 -> adminLogin();
                case 4 -> menu.displayMenu();
                case 5 -> running = false;
                default -> System.out.println("Please choose a valid option.");
            }
        }
        orderQueue.close();
        System.out.println("Thank you for using Campus Canteen!");
    }

    private void registerStudent() {
        String name = input.readLine("Name: ");
        String id = input.readLine("Student ID: ");
        String password = input.readLine("Password: ");
        try {
            Student student = new Student(name, id, password);
            auth.registerStudent(student);
            System.out.println("Registration successful. You can now log in.");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void studentLogin() {
        String id = input.readLine("Student ID: ");
        String password = input.readLine("Password: ");
        Student student = auth.loginStudent(id, password);
        if (student == null) {
            System.out.println("Invalid student ID or password.");
            return;
        }
        studentDashboard(student);
    }

    private void studentDashboard(Student student) {
        Cart cart = new Cart();
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- STUDENT DASHBOARD: " + student.getName() + " ---");
            System.out.println("1. View Menu  2. Search Food  3. Filter by Category");
            System.out.println("4. Add to Cart  5. Remove from Cart  6. View Cart");
            System.out.println("7. Place Order  8. Track Order  9. Cancel Order");
            System.out.println("10. Order History  11. Give Feedback  12. Logout");
            int choice = input.readInt("Choose: ");
            switch (choice) {
                case 1 -> menu.displayMenu();
                case 2 -> menu.searchByName(input.readLine("Food name: "));
                case 3 -> menu.showCategory(input.readLine("Category (Snacks/Meals/Drinks): "));
                case 4 -> addToCart(cart);
                case 5 -> {
                    int foodId = input.readInt("Food ID to remove: ");
                    System.out.println(cart.removeItem(foodId) ? "Item removed." : "Item not in cart.");
                }
                case 6 -> cart.displayCart();
                case 7 -> {
                    if (cart.isEmpty()) {
                        System.out.println("Your cart is empty.");
                    } else {
                        CanteenOrder order = orders.placeOrder(student, cart);
                        orderQueue.addOrder(order);
                        System.out.println("Order placed! Your token is: " + order.getToken().getNumber());
                    }
                }
                case 8 -> trackOrder();
                case 9 -> {
                    int token = input.readInt("Token to cancel: ");
                    System.out.println(orders.cancelOrder(token, student.getStudentId())
                            ? "Order cancelled." : "Cannot cancel this order (check token/status).");
                }
                case 10 -> orders.displayStudentOrders(student.getStudentId());
                case 11 -> giveFeedback(student);
                case 12 -> loggedIn = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void addToCart(Cart cart) {
        menu.displayMenu();
        int id = input.readInt("Enter food ID: ");
        int quantity = input.readInt("Quantity: ");
        FoodItem item = menu.findById(id);
        if (item == null || !item.isAvailable()) {
            System.out.println("Food item not found or unavailable.");
            return;
        }
        try {
            cart.addItem(item, quantity);
            System.out.println("Item added to cart.");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void trackOrder() {
        int token = input.readInt("Enter token number: ");
        CanteenOrder order = orders.findByToken(token);
        if (order == null) System.out.println("Order not found.");
        else System.out.println("Order status: " + order.getStatus());
    }

    private void giveFeedback(Student student) {
        int rating = input.readInt("Rating (1-5): ");
        String comment = input.readLine("Comment: ");
        try {
            Feedback feedback = new Feedback(student.getStudentId(), rating, comment);
            System.out.println("Thank you! " + feedback);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void adminLogin() {
        String username = input.readLine("Admin username: ");
        String password = input.readLine("Admin password: ");
        Admin admin = auth.loginAdmin(username, password);
        if (admin == null) {
            System.out.println("Invalid admin credentials.");
            return;
        }
        adminDashboard();
    }

    private void adminDashboard() {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- ADMIN DASHBOARD ---");
            System.out.println("1. View Menu  2. Add Food  3. Update Food Price");
            System.out.println("4. Delete Food  5. Update Stock  6. View All Orders");
            System.out.println("7. Update Order Status  8. Sales & Popular Items  9. Logout");
            int choice = input.readInt("Choose: ");
            switch (choice) {
                case 1 -> menu.displayMenu();
                case 2 -> {
                    int id = input.readInt("New food ID: ");
                    String name = input.readLine("Food name: ");
                    String category = input.readLine("Category: ");
                    double price = input.readDouble("Price: ");
                    int stock = input.readInt("Stock quantity: ");
                    try {
                        menu.addFood(new FoodItem(id, name, category, price, stock));
                        System.out.println("Food item added.");
                    } catch (IllegalArgumentException ex) {
                        System.out.println(ex.getMessage());
                    }
                }
                case 3 -> {
                    int id = input.readInt("Food ID: ");
                    double price = input.readDouble("New price: ");
                    System.out.println(menu.updatePrice(id, price) ? "Price updated." : "Invalid ID/price.");
                }
                case 4 -> {
                    int id = input.readInt("Food ID to delete: ");
                    System.out.println(menu.deleteFood(id) ? "Food deleted." : "Food ID not found.");
                }
                case 5 -> {
                    int id = input.readInt("Food ID: ");
                    int stock = input.readInt("New stock: ");
                    inventory.updateStock(id, stock);
                }
                case 6 -> orders.displayAllOrders();
                case 7 -> {
                    int token = input.readInt("Token number: ");
                    CanteenOrder order = orders.findByToken(token);
                    if (order == null) System.out.println("Order not found.");
                    else {
                        System.out.println("1 Pending  2 Preparing  3 Ready  4 Completed  5 Cancelled");
                        int status = input.readInt("New status: ");
                        if (status >= 1 && status <= 5) {
                            order.setStatus(OrderStatus.values()[status - 1]);
                            System.out.println("Status updated.");
                        } else System.out.println("Invalid status.");
                    }
                }
                case 8 -> reports.printDailySummary();
                case 9 -> loggedIn = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
