package StudentManagement;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n-- Student Management System --");
            System.out.println("1. Create Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: controller.createStudent(); break;
                case 2: controller.displayStudents(); break;
                case 3: controller.viewStudentById(); break;
                case 4: controller.deleteStudent(); break;
                case 5: System.out.println("🚪 Exiting system..."); running = false; break;
                default: System.out.println("⚠ Invalid choice, please try again!");
            }
        }
        sc.close();
    }
}
