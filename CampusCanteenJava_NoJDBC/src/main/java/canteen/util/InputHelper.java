package canteen.util;

import canteen.app.*;
import canteen.model.*;
import canteen.service.*;

import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner = new Scanner(System.in);
    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    public int readInt(String prompt) {
        while (true) {
            try { return Integer.parseInt(readLine(prompt)); }
            catch (NumberFormatException ex) { System.out.println("Please enter a whole number."); }
        }
    }
    public double readDouble(String prompt) {
        while (true) {
            try { return Double.parseDouble(readLine(prompt)); }
            catch (NumberFormatException ex) { System.out.println("Please enter a valid amount."); }
        }
    }
}
