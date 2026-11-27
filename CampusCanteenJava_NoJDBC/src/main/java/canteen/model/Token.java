package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class Token {
    private final int number;
    public Token(int number) { this.number = number; }
    public int getNumber() { return number; }
}
