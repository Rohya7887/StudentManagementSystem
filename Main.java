public class Main {
    
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagement sm = new StudentManagement(sc);

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    sm.addStudent();
                    break;
                case "2":
                    sm.updateStudent();
                    break;
                case "3":
                    sm.deleteStudent();
                    break;
                case "4":
                    System.out.print("Enter ID to search: ");
                    int id = safeParseInt(sc);
                    Student s = sm.search(id);
                    System.out.println(s != null ? s : "Not Found");
                    break;
                case "5":
                    sm.displayAll();
                    break;
                case "6":
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice! Please enter 1-6.");
            }
        }
    }

    private static int safeParseInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Enter again: ");
            }
        }
    }
}
