
package studentmanagement;

public class PositiveFeedback extends Feedback {

    private String reward;

    public PositiveFeedback(int studentId, String message, String reward) {
        super(studentId, message);
        this.reward = reward;
    }

    @Override
    public void applyAction() {
        System.out.println("Reward given: " + reward);
    }

    @Override
    public void displayFeedback() {
        System.out.println("Feedback Type: Positive");
        System.out.println("Student ID: " + getStudentId());
        System.out.println("Message: " + getMessage());
        System.out.println("Date: " + getDate());
        System.out.println("Reward: " + reward);
    }
}
