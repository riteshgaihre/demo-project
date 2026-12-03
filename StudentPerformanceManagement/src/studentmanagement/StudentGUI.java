
package studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

public class StudentGUI extends JFrame {

    private StudentManager manager;
    private String filename;

    private DefaultTableModel tableModel;
    private JTable studentTable;

    public StudentGUI(StudentManager manager, String filename) {

        this.manager = manager;
        this.filename = filename;

        setTitle("Student Performance Management System");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createInterface();
        refreshTable();

        setVisible(true);
    }

    // Create the graphical interface
    private void createInterface() {

        String[] columns = {
            "ID", "Name", "Email", "Course", "Marks", "Performance"
        };

        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(studentTable);

        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton searchButton = new JButton("Search Student");
        JButton refreshButton = new JButton("Refresh");
        JButton saveButton = new JButton("Save Records");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(saveButton);

        add(new JLabel("Student Performance Management System",
                SwingConstants.CENTER), BorderLayout.NORTH);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        searchButton.addActionListener(e -> searchStudent());
        refreshButton.addActionListener(e -> refreshTable());
        saveButton.addActionListener(e -> saveRecords());
    }

    // Display student records
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Student student : manager.getStudents()) {

            Object[] row = {
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                student.getMarks(),
                student.getPerformanceStatus()
            };

            tableModel.addRow(row);
        }
    }

    // Add student
    private void addStudent() {

        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog(this, "Enter student ID:")
            );

            if (id <= 0 || manager.searchStudent(id) != null) {
                JOptionPane.showMessageDialog(this,
                        "Invalid or existing student ID.");
                return;
            }

            String name = JOptionPane.showInputDialog(this, "Enter name:");
            String email = JOptionPane.showInputDialog(this, "Enter email:");
            String course = JOptionPane.showInputDialog(this, "Enter course:");

            if (name == null || email == null || course == null ||
                name.trim().isEmpty() || email.trim().isEmpty() ||
                course.trim().isEmpty() || name.contains(",") ||
                email.contains(",") || course.contains(",")) {

                JOptionPane.showMessageDialog(this, "Invalid student details.");
                return;
            }

            double marks = Double.parseDouble(
                JOptionPane.showInputDialog(this, "Enter marks (0-100):")
            );

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this,
                        "Marks must be between 0 and 100.");
                return;
            }

            Student student = new Student(
                id, name.trim(), email.trim(), course.trim(), marks
            );

            manager.addStudent(student);
            refreshTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (NullPointerException e) {
            // User cancelled the input dialog.
        }
    }

    // Update student
    private void updateStudent() {

        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog(this, "Enter student ID to update:")
            );

            Student student = manager.searchStudent(id);

            if (student == null) {
                JOptionPane.showMessageDialog(this, "Student not found.");
                return;
            }

            String name = JOptionPane.showInputDialog(
                this, "Enter new name:", student.getName()
            );

            String email = JOptionPane.showInputDialog(
                this, "Enter new email:", student.getEmail()
            );

            String course = JOptionPane.showInputDialog(
                this, "Enter new course:", student.getCourse()
            );

            if (name == null || email == null || course == null ||
                name.trim().isEmpty() || email.trim().isEmpty() ||
                course.trim().isEmpty() || name.contains(",") ||
                email.contains(",") || course.contains(",")) {

                JOptionPane.showMessageDialog(this, "Invalid student details.");
                return;
            }

            double marks = Double.parseDouble(
                JOptionPane.showInputDialog(
                    this, "Enter new marks (0-100):", student.getMarks()
                )
            );

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this,
                        "Marks must be between 0 and 100.");
                return;
            }

            manager.updateStudent(
                id, name.trim(), email.trim(), course.trim(), marks
            );

            refreshTable();

            JOptionPane.showMessageDialog(this, "Student updated successfully.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (NullPointerException e) {
            // User cancelled the input dialog.
        }
    }

    // Delete student
    private void deleteStudent() {

        try {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog(this, "Enter student ID to delete:")
            );

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                if (manager.deleteStudent(id)) {
                    refreshTable();
                    JOptionPane.showMessageDialog(this,
                            "Student deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(this, "Student not found.");
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        } catch (NullPointerException e) {
            // User cancelled the input dialog.
        }
    }

    
// Search student by ID or name
private void searchStudent() {

    String[] options = {"Search by ID", "Search by Name"};

    int choice = JOptionPane.showOptionDialog(
        this,
        "Choose search method:",
        "Search Student",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[0]
    );

    if (choice == 0) {

        String idInput = JOptionPane.showInputDialog(
            this, "Enter student ID:"
        );

        if (idInput == null) {
            return;
        }

        try {
            int id = Integer.parseInt(idInput.trim());
            Student student = manager.searchStudent(id);

            if (student != null) {
                JOptionPane.showMessageDialog(this,
                    "Name: " + student.getName() +
                    "\nEmail: " + student.getEmail() +
                    "\nCourse: " + student.getCourse() +
                    "\nMarks: " + student.getMarks() +
                    "\nPerformance: " + student.getPerformanceStatus()
                );
            } else {
                JOptionPane.showMessageDialog(this, "Student not found.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        }

    } else if (choice == 1) {

        String name = JOptionPane.showInputDialog(
            this, "Enter student name:"
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        StringBuilder results = new StringBuilder();

        for (Student student : manager.getStudents()) {

            if (student.getName().toLowerCase()
                    .contains(name.trim().toLowerCase())) {

                results.append("ID: ").append(student.getId())
                    .append("\nName: ").append(student.getName())
                    .append("\nEmail: ").append(student.getEmail())
                    .append("\nCourse: ").append(student.getCourse())
                    .append("\nMarks: ").append(student.getMarks())
                    .append("\nPerformance: ")
                    .append(student.getPerformanceStatus())
                    .append("\n-------------------------\n");
            }
        }

        if (results.length() > 0) {
            JOptionPane.showMessageDialog(this, results.toString());
        } else {
            JOptionPane.showMessageDialog(this, "Student not found.");
        }
    }
}


    // Save records to text file
    private void saveRecords() {

        try {
            FileHandler.saveStudents(filename, manager);

            JOptionPane.showMessageDialog(this,
                    "Student records saved successfully.");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving records: " + e.getMessage());
        }
    }
}
