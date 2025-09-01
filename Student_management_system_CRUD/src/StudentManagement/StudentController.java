package StudentManagement;
import java.util.*;

public class StudentController {
    private List<Student> students;
    private StudentView studentView;
    private Scanner sc;

    public StudentController() {
        students = new ArrayList<>();
        studentView = new StudentView();
        sc = new Scanner(System.in);
    }

    // Add a new student
    public void createStudent() {
        Student student = studentView.createStudent();
        students.add(student);
        System.out.println("✅ Student created successfully!");
    }

    // Display all students
    public void displayStudents() {
        studentView.displayStudents(students);
    }

    // View student by ID
    public void viewStudentById() {
        System.out.print("Enter Student ID to view: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.getId().equals(id)) {
                studentView.displaySingleStudent(s);
                return;
            }
        }
        studentView.showNotFound(id);
    }

    // Delete student by ID
    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = sc.nextLine();

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getId().equals(id)) {
                it.remove();
                studentView.showDeleteSuccess(id);
                return;
            }
        }
        studentView.showNotFound(id);
    }
}
