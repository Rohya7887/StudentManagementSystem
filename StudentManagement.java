import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class StudentManagement {
    private final ArrayList<Student> students = new ArrayList<>();
    private final Scanner sc;

    public StudentManagement(Scanner sc) {
        this.sc = sc;
    }

    // Add student
    public void addStudent() {
        System.out.print("Enter ID: ");
        int id = readInt();

        if (search(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = readInt();

        System.out.print("Enter Course: ");
        String course = sc.nextLine().trim();

        students.add(new Student(id, name, age, course));
        System.out.println("Student Added Successfully!");
    }

    // Search by id
    public Student search(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    // Update student
    public void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = readInt();

        Student s = search(id);
        if (s == null) {
            System.out.println("Student Not Found!");
            return;
        }

        System.out.print("Enter New Name (press Enter to keep '" + s.getName() + "'): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.setName(name);

        System.out.print("Enter New Age (or press Enter to keep '" + s.getAge() + "'): ");
        String ageLine = sc.nextLine().trim();
        if (!ageLine.isEmpty()) {
            try {
                int age = Integer.parseInt(ageLine);
                s.setAge(age);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age input. Keeping old age.");
            }
        }

        System.out.print("Enter New Course (press Enter to keep '" + s.getCourse() + "'): ");
        String course = sc.nextLine().trim();
        if (!course.isEmpty()) s.setCourse(course);

        System.out.println("Update Successful!");
    }

    // Delete student
    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = readInt();

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    // Display all
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No Records Available!");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Helper to safely read an int (consumes newline)
    private int readInt() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter again: ");
            }
        }
    }
}
