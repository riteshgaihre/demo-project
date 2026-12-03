
package studentmanagement;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add student
    public void addStudent(Student student) {

        if (searchStudent(student.getId()) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully.");
    }

    // View all students
    public void viewAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayDetails();
            System.out.println("-------------------------");
        }
    }

    // Search student by ID
    public Student searchStudent(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Search students by name
    public void searchStudentByName(String name) {

        boolean found = false;

        for (Student student : students) {

            if (student.getName().toLowerCase()
                    .contains(name.toLowerCase())) {

                student.displayDetails();
                System.out.println("-------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found with that name.");
        }
    }

    // Update student
    public boolean updateStudent(int id, String name, String email,
                                 String course, double marks) {

        Student student = searchStudent(id);

        if (student == null) {
            return false;
        }

        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);
        student.setMarks(marks);

        return true;
    }

    // Delete student
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null) {
            return false;
        }

        students.remove(student);
        return true;
    }

    // Get student list
    public ArrayList<Student> getStudents() {
        return students;
    }
}
