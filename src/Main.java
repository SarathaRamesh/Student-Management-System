import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Grade: ");
                    String grade = sc.next();
                    dao.addStudent(new Student(name, age, grade));
                    break;
                case 2:
                    List<Student> students = dao.getAllStudents();
                    System.out.println("\nID | Name | Age | Grade");
                    for (Student s : students)
                        System.out.println(s);
                    break;
                case 3:
                    System.out.print("Enter ID to Update: ");
                    int idU = sc.nextInt();
                    System.out.print("New Name: ");
                    String nameU = sc.next();
                    System.out.print("New Age: ");
                    int ageU = sc.nextInt();
                    System.out.print("New Grade: ");
                    String gradeU = sc.next();
                    dao.updateStudent(idU, nameU, ageU, gradeU);
                    break;
                case 4:
                    System.out.print("Enter ID to Delete: ");
                    int idD = sc.nextInt();
                    dao.deleteStudent(idD);
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
