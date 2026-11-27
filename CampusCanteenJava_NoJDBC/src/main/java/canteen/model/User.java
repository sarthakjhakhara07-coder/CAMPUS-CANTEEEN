package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public abstract class User {
    private final String name;
    private final String username;
    private final String password;

    protected User(String name, String username, String password) {
        if (name == null || name.isBlank() || username == null || username.isBlank()
                || password == null || password.isBlank()) {
            throw new IllegalArgumentException("All fields are required.");
        }
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public String getName() { return name; }
    public String getUsername() { return username; }
    public boolean checkPassword(String value) { return password.equals(value); }
    String getPasswordForStorage() { return password; }
}
