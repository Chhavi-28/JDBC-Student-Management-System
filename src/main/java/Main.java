import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();

                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter student age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter student course: ");
                    String course = sc.nextLine();

                    studentDAO.addStudent(name, age, course);
                    break;

               

                case 2:
                    List<Student> students = studentDAO.getAllStudents();

                    for (Student s : students) {
                        System.out.println(
                            s.getId() + " | " +
                            s.getName() + " | " +
                            s.getAge() + " | " +
                            s.getCourse()
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();

                    Student student = studentDAO.searchStudent(id);

                    if (student != null) {
                        System.out.println("Student Found!");
                        System.out.println("ID: " + student.getId());
                        System.out.println("Name: " + student.getName());
                        System.out.println("Age: " + student.getAge());
                        System.out.println("Course: " + student.getCourse());
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new course: ");
                    String newCourse = sc.nextLine();

                    studentDAO.updateStudent(updateId, newCourse);
                    break;

                case 5:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = sc.nextInt();

                    studentDAO.deleteStudent(deleteId);
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}