
package studentmanagement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner input = new Scanner(System.in);
    private static StudentManager manager = new StudentManager();
    private static ArrayList<Feedback> feedbackList = new ArrayList<>();

    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {

        // Load existing student records
        try {
            FileHandler.loadStudents(FILE_NAME, manager);
            System.out.println("Student records loaded successfully.");
        } catch (IOException e) {
            System.out.println("Student file not found or could not be read.");
            System.out.println("Starting with an empty student list.");
        }

        int choice;

        do {
            displayMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    manager.viewAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    evaluateStudent();
                    break;

                case 7:
                    viewFeedback();
                    break;

                case 8:
                    saveRecords();
                    break;

                case 9:
                    saveRecords();
                    System.out.println("Exiting Student Performance Management System.");
                    break;

                case 10:
                    new StudentGUI(manager, FILE_NAME);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 9);

        input.close();
    }

    // Display menu
    private static void displayMenu() {

        System.out.println("\n====================================");
        System.out.println(" STUDENT PERFORMANCE MANAGEMENT");
        System.out.println("====================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Evaluate Student Performance");
        System.out.println("7. View Feedback History");
        System.out.println("8. Save Student Records");
        System.out.println("9. Exit");
        System.out.println("10. Open Graphical Interface");
        System.out.println("====================================");
    }

    // Add student
    private static void addStudent() {

        System.out.println("\n--- Add New Student ---");

        int id;

        while (true) {
            id = readInt("Enter student ID: ");

            if (id > 0) {
                break;
            }

            System.out.println("Student ID must be a positive number.");
        }

        if (manager.searchStudent(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        String name = readText("Enter student name: ");
        String email = readEmail("Enter student email: ");
        String course = readText("Enter course: ");
        double marks = readMarks("Enter student marks: ");

        Student student = new Student(id, name, email, course, marks);

        manager.addStudent(student);
    }

    // Search student by ID or name
    private static void searchStudent() {

        System.out.println("\n--- Search Student ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");

        int choice = readInt("Enter your choice: ");

        if (choice == 1) {

            int id = readInt("Enter student ID: ");

            Student student = manager.searchStudent(id);

            if (student != null) {
                student.displayDetails();
            } else {
                System.out.println("Student not found.");
            }

        } else if (choice == 2) {

            String name = readText("Enter student name: ");
            manager.searchStudentByName(name);

        } else {
            System.out.println("Invalid search option.");
        }
    }

    // Update student
    private static void updateStudent() {

        System.out.println("\n--- Update Student ---");

        int id = readInt("Enter student ID: ");

        Student student = manager.searchStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = readText("Enter new name: ");
        String email = readEmail("Enter new email: ");
        String course = readText("Enter new course: ");
        double marks = readMarks("Enter new marks (0-100): ");

        boolean updated = manager.updateStudent(
            id, name, email, course, marks
        );

        if (updated) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Unable to update student.");
        }
    }

    // Delete student
    private static void deleteStudent() {

        System.out.println("\n--- Delete Student ---");

        int id = readInt("Enter student ID: ");

        boolean deleted = manager.deleteStudent(id);

        if (deleted) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Evaluate student performance and record feedback
    private static void evaluateStudent() {

        System.out.println("\n--- Student Performance Evaluation ---");

        int id = readInt("Enter student ID: ");

        Student student = manager.searchStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Student: " + student.getName());
        System.out.println("Marks: " + student.getMarks());
        System.out.println("Performance: " + student.getPerformanceStatus());

        String message;
        Feedback feedback;

    if (student.getMarks() >= 80) {
    message = readText("Enter positive feedback: ");
    feedback = new PositiveFeedback(id, message, "Certificate of Achievement");
} else {
    message = readText("Enter improvement feedback: ");
    feedback = new NegativeFeedback(id, message, "Academic improvement plan");
}

        feedbackList.add(feedback);

        feedback.displayFeedback();
        feedback.applyAction();

        System.out.println("Feedback recorded successfully.");
    }

    // View feedback history
    private static void viewFeedback() {

        System.out.println("\n--- Feedback History ---");

        if (feedbackList.isEmpty()) {
            System.out.println("No feedback records found.");
            return;
        }

        for (Feedback feedback : feedbackList) {
            feedback.displayFeedback();
            System.out.println("-------------------------");
        }
    }

    // Save student records
    private static void saveRecords() {

        try {
            FileHandler.saveStudents(FILE_NAME, manager);
        } catch (IOException e) {
            System.out.println("Error saving student records: " + e.getMessage());
        }
    }

    // Read integer input safely
    private static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // Read text input
    private static String readText(String message) {

        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();

            if (!value.isEmpty() && !value.contains(",")) {
                return value;
            }

            System.out.println("Please enter valid text without commas.");
        }
    }

    // Read email input
    private static String readEmail(String message) {

        while (true) {
            System.out.print(message);
            String email = input.nextLine().trim();

            if (email.contains("@") && email.endsWith(".com")
                    && !email.contains(",") && !email.contains(" ")) {
                return email;
            }

            System.out.println("Invalid email. Please try again.");
        }
    }

    // Read marks between 0 and 100
    private static double readMarks(String message) {

        while (true) {
            try {
                System.out.print(message);
                double marks = Double.parseDouble(input.nextLine().trim());

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println("Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
