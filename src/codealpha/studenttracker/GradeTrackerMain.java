package codealpha.studenttracker;

import java.util.Scanner;

public class GradeTrackerMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GradeTracker tracker = new GradeTracker();

        while (true) {
            System.out.println("\n--- STUDENT GRADE TRACKER ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Statistics");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    tracker.addStudent(name, marks);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    tracker.displayAllStudents();
                    break;

                case 3:
                    tracker.displayStatistics();
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}