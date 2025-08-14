package Task2;

import java.util.Scanner;

public class Testclass {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
LogicStudent student =new LogicStudent();



        while (true) {
            System.out.println("\n==== Student Menu ====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student by ID");
            System.out.println("3. Display Students");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter Grade: ");
                int grade = sc.nextInt();

                student.addStudent(new Ourstudent(id, name, grade));
                System.out.println("✅ Student Added.");

            } else if (choice == 2) {
                System.out.print("Enter ID to remove: ");
                int id = sc.nextInt();
                student.removeStudent(id);
                System.out.println("🗑️ Student Removed (if found).");

            } else if (choice == 3) {
                student.displayOurStudent();

            } else if (choice == 0) {
                System.out.println("👋 Exiting...");
                break;

            } else {
                System.out.println("❌ Invalid choice, try again.");
            }
        }

























    }
}
