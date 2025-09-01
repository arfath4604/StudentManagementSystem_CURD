package StudentManagement;
import java.util.*;

public class StudentView {
    private Scanner sc = new Scanner(System.in);

    // Create student (input from user)
    public Student createStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Student Grade (single char): ");
        char grade = sc.nextLine().charAt(0);

        return new Student(id, name, age, grade);
    }

    // Display all students
    public void displayStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("⚠ No students available.");
        } else {
            System.out.println("\n-- Student List --");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // Display a single student
    public void displaySingleStudent(Student student) {
        System.out.println("🎓 Student Details: " + student);
    }

    // Show not found message
    public void showNotFound(String id) {
        System.out.println("⚠ Student with ID " + id + " not found.");
    }

    // Show delete confirmation
    public void showDeleteSuccess(String id) {
        System.out.println("🗑 Student with ID " + id + " deleted.");
    }
}
