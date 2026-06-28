import java.util.Scanner;

public class StudentGradeSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== Student Grade System =====");

        // Student Name
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        int total = 0;

        // Input marks for 5 subjects
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter marks for Subject " + i + ": ");
            total += input.nextInt();
        }

        // Calculate average
        double average = total / 5.0;

        // Determine grade
        char grade;

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Display result
        System.out.println("\n===== Student Report =====");
        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total);
        System.out.println("Average      : " + average);
        System.out.println("Grade        : " + grade);

        input.close();
    }
}