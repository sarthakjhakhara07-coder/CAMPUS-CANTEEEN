package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class Student extends User {
    public Student(String name, String studentId, String password) {
        super(name, studentId, password);
    }
    public String getStudentId() { return getUsername(); }
}
