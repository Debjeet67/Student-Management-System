import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  // Clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student s = new Student(id, name, age, course);
                    students.add(s);
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\nStudent List:");
                        for (Student stu : students) {
                            stu.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ID of student to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    boolean foundUpdate = false;

                    for (Student stu : students) {
                        if (stu.getId() == updateId) {
                            System.out.print("Enter new name: ");
                            stu.setName(sc.nextLine());
                            System.out.print("Enter new age: ");
                            stu.setAge(sc.nextInt());
                            sc.nextLine();
                            System.out.print("Enter new course: ");
                            stu.setCourse(sc.nextLine());
                            System.out.println("Student updated.");
                            foundUpdate = true;
                            break;
                        }
                    }
                    if (!foundUpdate) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID of student to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    boolean foundDelete = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getId() == deleteId) {
                            students.remove(i);
                            System.out.println("Student deleted.");
                            foundDelete = true;
                            break;
                        }
                    }
                    if (!foundDelete) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    System.out.println("Search by: 1. ID  2. Name");
                    int searchChoice = sc.nextInt();
                    sc.nextLine();
                    boolean foundSearch = false;

                    if (searchChoice == 1) {
                        System.out.print("Enter ID: ");
                        int searchId = sc.nextInt();
                        for (Student stu : students) {
                        if (stu.getId() == searchId) {
                        stu.display();
                        foundSearch = true;
                        break;
                        }
                    }
                } else if (searchChoice == 2) {
                        System.out.print("Enter Name: ");
                        String searchName = sc.nextLine();
                        for (Student stu : students) {
                        if (stu.getName().equalsIgnoreCase(searchName)) {
                        stu.display();
                        foundSearch = true;
                        }
                    }
                }

                    if (!foundSearch) {
                        System.out.println("Student not found.");
                    }
                    break;



                case 6:
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        sc.close();
    }
}


