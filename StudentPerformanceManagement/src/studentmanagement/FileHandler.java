
package studentmanagement;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandler {

    // Load students from text file
    public static void loadStudents(String filename, StudentManager manager)
            throws IOException {

        File file = new File(filename);
        Scanner fileReader = new Scanner(file);

        while (fileReader.hasNextLine()) {

            String line = fileReader.nextLine();
            String[] data = line.split(",", -1);

            if (data.length != 5) {
                System.out.println("Invalid record skipped: " + line);
                continue;
            }

            try {
                int id = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                String email = data[2].trim();
                String course = data[3].trim();
                double marks = Double.parseDouble(data[4].trim());

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks. Record skipped.");
                    continue;
                }

                Student student = new Student(
                    id, name, email, course, marks
                );

                manager.addStudent(student);

            } catch (NumberFormatException e) {
                System.out.println("Invalid student data skipped: " + line);
            }
        }

        fileReader.close();
    }

    // Save students to text file
    public static void saveStudents(String filename, StudentManager manager)
            throws IOException {

        FileWriter writer = new FileWriter(filename);

        for (Student student : manager.getStudents()) {

            writer.write(
                student.getId() + "," +
                student.getName() + "," +
                student.getEmail() + "," +
                student.getCourse() + "," +
                student.getMarks() + "\n"
            );
        }

        writer.close();

        System.out.println("Student records saved successfully.");
    }
}
