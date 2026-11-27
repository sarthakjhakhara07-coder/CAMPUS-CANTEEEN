package canteen.util;

import canteen.app.*;
import canteen.model.*;
import canteen.service.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {
    public void saveReceipt(CanteenOrder order) {
        File folder = new File("receipts");
        if (!folder.exists()) folder.mkdirs();
        File file = new File(folder, "receipt_" + order.getToken().getNumber() + ".txt");
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("CAMPUS CANTEEN RECEIPT\n");
            writer.write("Student ID: " + order.getStudentId() + "\n");
            writer.write("Token: " + order.getToken().getNumber() + "\n");
            for (OrderItem item : order.getItems()) writer.write(item + "\n");
            writer.write("Total: Rs." + order.getTotal() + "\n");
            writer.write("Payment: " + order.getPayment().getMethod() + "\n");
        } catch (IOException ex) {
            System.out.println("Receipt could not be saved: " + ex.getMessage());
        }
    }
}
