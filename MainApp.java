import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n1. Add");
            System.out.println("2. View");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");

            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Marks: ");
                    int marks = sc.nextInt();

                    dao.addStudent(new Student(0, name, email, marks));
                    break;

                case 2:
                    dao.getStudents();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    System.out.print("New Marks: ");
                    int newMarks = sc.nextInt();

                    dao.updateStudent(id, newMarks);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int delId = sc.nextInt();

                    dao.deleteStudent(delId);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}