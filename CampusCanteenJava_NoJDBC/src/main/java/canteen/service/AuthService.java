package canteen.service;

import canteen.app.*;
import canteen.model.*;
import canteen.util.*;

import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private final List<Student> students = new ArrayList<>();
    private final Admin admin = new Admin("admin", "admin123");

    public void registerStudent(Student student) {
        for (Student existing : students) {
            if (existing.getStudentId().equalsIgnoreCase(student.getStudentId()))
                throw new IllegalArgumentException("Student ID is already registered.");
        }
        students.add(student);
    }
    public Student loginStudent(String id, String password) {
        for (Student student : students)
            if (student.getStudentId().equalsIgnoreCase(id) && student.checkPassword(password)) return student;
        return null;
    }
    public Admin loginAdmin(String username, String password) {
        return admin.getUsername().equals(username) && admin.checkPassword(password) ? admin : null;
    }
}
