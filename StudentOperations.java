
public interface StudentOperations {

    void enrollStudent(Student student);

    boolean assignGrade(int id, double marks);

    Student searchStudent(int id);

    void generateReport();

    void saveToFile();

    void loadFromFile();
}
