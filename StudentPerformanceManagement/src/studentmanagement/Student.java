
package studentmanagement;

public class Student extends Person {

    private String course;
    private double marks;

    public Student(int id, String name, String email,
                   String course, double marks) {

        super(id, name, email);
        this.course = course;
        this.marks = marks;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getPerformanceStatus() {

        if (marks >= 80) {
            return "Excellent";
        } else if (marks >= 50) {
            return "Satisfactory";
        } else {
            return "Needs Improvement";
        }
    }

    @Override
    public void displayDetails() {

        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Performance: " + getPerformanceStatus());
    }
}
