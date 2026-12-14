
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        manager.loadFromFile();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol Student");
            System.out.println("2. Assign Grade");
            System.out.println("3. Search Student");
            System.out.println("4. Generate Report");
            System.out.println("5. Save Records");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student student = new Student(id, name, course);
                    manager.enrollStudent(student);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    manager.assignGrade(id, marks);
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    Student found = manager.searchStudent(id);

                    if (found != null) {
                        System.out.println("Name: " + found.getName());
                        System.out.println("Course: " + found.getCourse());
                        System.out.println("Marks: " + found.getMarks());
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    manager.generateReport();
                    break;

                case 5:
                    manager.saveToFile();
                    break;

                case 6:
                    manager.saveToFile();
                    System.out.println("Exiting Student Management System.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
