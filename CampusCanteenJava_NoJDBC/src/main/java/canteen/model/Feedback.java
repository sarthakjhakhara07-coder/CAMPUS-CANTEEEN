package canteen.model;

import canteen.app.*;
import canteen.service.*;
import canteen.util.*;

public class Feedback {
    private final String studentId;
    private final int rating;
    private final String comment;
    public Feedback(String studentId, int rating, String comment) {
        if (rating < 1 || rating > 5) throw new IllegalArgumentException("Rating must be between 1 and 5.");
        this.studentId = studentId;
        this.rating = rating;
        this.comment = comment == null ? "" : comment;
    }
    public String toString() { return "Feedback saved locally for " + studentId + ": " + rating + "/5 - " + comment; }
}
