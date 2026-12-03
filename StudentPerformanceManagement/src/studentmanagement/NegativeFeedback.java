
package studentmanagement;

public class NegativeFeedback extends Feedback {

    private String penalty;

    public NegativeFeedback(int studentId, String message, String penalty) {
        super(studentId, message);
        this.penalty = penalty;
    }

    @Override
    public void applyAction() {
        System.out.println("Penalty action: " + penalty);
    }

    @Override
    public void displayFeedback() {
        System.out.println("Feedback Type: Negative");
        System.out.println("Student ID: " + getStudentId());
        System.out.println("Message: " + getMessage());
        System.out.println("Date: " + getDate());
        System.out.println("Penalty: " + penalty);
    }
}
