import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-15s | Age: %-3d | Course: %s", id, name, age, course);
    }
}

public class StudentManagementSystem {
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            int choice = getValidIntInput();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option! Choice must be 1-6.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = getValidIntInput();

        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.println("Error: Student with ID " + id + " already exists.");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = getValidIntInput();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        studentList.add(new Student(id, name, age, course));
        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- LIST OF STUDENTS ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    private static void searchStudent() {
        System.out.print("Enter Student ID to Search: ");
        int id = getValidIntInput();

        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.println("Student Found:\n" + s);
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to Update: ");
        int id = getValidIntInput();

        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.print("Enter New Name: ");
                s.setName(scanner.nextLine());

                System.out.print("Enter New Age: ");
                s.setAge(getValidIntInput());

                System.out.print("Enter New Course: ");
                s.setCourse(scanner.nextLine());

                System.out.println("Student record updated successfully!");
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to Delete: ");
        int id = getValidIntInput();

        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getId() == id) {
                iterator.remove();
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    private static int getValidIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a valid integer: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
    }
}