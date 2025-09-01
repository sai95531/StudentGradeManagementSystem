import java.util.Scanner;

class Student {
    String name;
    int marks[];
    int total;
    double average;
    char grade;

    // Constructor
    Student(String name, int subjects) {
        this.name = name;
        marks = new int[subjects];
    }

    // Method to calculate total, average, grade
    void calculateResults() {
        total = 0;
        for (int m : marks) {
            total += m;
        }
        average = (double) total / marks.length;

        if (average >= 90) grade = 'A';
        else if (average >= 75) grade = 'B';
        else if (average >= 60) grade = 'C';
        else if (average >= 40) grade = 'D';
        else grade = 'F';
    }

    void display() {
        System.out.println("\n--- Student Report ---");
        System.out.println("Name   : " + name);
        System.out.println("Total  : " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade  : " + grade);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjectCount = sc.nextInt();

        Student students[] = new Student[studentCount];

        // Input details for each student
        for (int i = 0; i < studentCount; i++) {
            sc.nextLine(); // consume newline
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();

            students[i] = new Student(name, subjectCount);

            for (int j = 0; j < subjectCount; j++) {
                System.out.print("Enter marks for " + name + " in subject " + (j + 1) + ": ");
                students[i].marks[j] = sc.nextInt();
            }

            students[i].calculateResults();
        }

        // Display reports for all students
        System.out.println("\n===== All Student Reports =====");
        for (Student s : students) {
            s.display();
        }

        sc.close();
    }
}