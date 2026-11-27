package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class Admin extends User {
    public Admin(String username, String password) {
        super("Canteen Administrator", username, password);
    }
}
