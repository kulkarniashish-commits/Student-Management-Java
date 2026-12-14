
import java.util.ArrayList;
import java.io.*;

public class StudentManager implements StudentOperations {

    private ArrayList<Student> students = new ArrayList<>();

    // Enrol student
    public void enrollStudent(Student student) {
        if (searchStudent(student.getId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student enrolled successfully!");
    }

    // Assign grade
    public boolean assignGrade(int id, double marks) {
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return false;
        }

        Student student = searchStudent(id);

        if (student != null) {
            student.setMarks(marks);
            System.out.println("Grade assigned successfully!");
            return true;
        }

        System.out.println("Student not found!");
        return false;
    }

    // Search student
    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Generate report
    public void generateReport() {
        System.out.println("\n--- Student Report ---");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Course: " + s.getCourse());
            System.out.println("Marks: " + s.getMarks());
            System.out.println("-------------------");
        }
    }

    // Save records
    public void saveToFile() {
        try (PrintWriter writer =
             new PrintWriter(new FileWriter("students.txt"))) {

            for (Student s : students) {
                writer.println(s.getId() + "," +
                    s.getName() + "," +
                    s.getCourse() + "," +
                    s.getMarks());
            }

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    // Load records
    public void loadFromFile() {
        File file = new File("students.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);

                    if (searchStudent(id) == null) {
                        Student s = new Student(
                            id, data[1], data[2]
                        );

                        s.setMarks(Double.parseDouble(data[3]));
                        students.add(s);
                    }
                }
            }

            System.out.println("Data loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data!");
        }
    }
}
