package codealpha.studenttracker;

import java.util.ArrayList;

public class GradeTracker {
    private ArrayList<Student> students;

    public GradeTracker() {
        students = new ArrayList<>();
    }

    public void addStudent(String name, double marks) {
        students.add(new Student(name, marks));
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void displayStatistics() {
        if (students.isEmpty()) {
            System.out.println("No student records to calculate statistics.");
            return;
        }

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        for (Student s : students) {
            double marks = s.getMarks();
            total += marks;
            if (marks > highest) highest = marks;
            if (marks < lowest) lowest = marks;
        }

        double average = total / students.size();

        System.out.println("\n--- Summary Report ---");
        System.out.println("Total Students: " + students.size());
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
    }
}