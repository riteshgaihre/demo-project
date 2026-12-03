
package studentmanagement;

import java.time.LocalDate;

public abstract class Feedback {

    private int studentId;
    private String message;
    private LocalDate date;

    public Feedback(int studentId, String message) {
        this.studentId = studentId;
        this.message = message;
        this.date = LocalDate.now();
    }

    public int getStudentId() {
        return studentId;
    }

    public String getMessage() {
        return message;
    }

    public LocalDate getDate() {
        return date;
    }

    public abstract void applyAction();

    public abstract void displayFeedback();
}
