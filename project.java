import java.util.Scanner;

public class StudentCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input marks
        System.out.print("Enter marks of Subject 1: ");
        int sub1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        int sub2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        int sub3 = sc.nextInt();

        System.out.print("Enter marks of Subject 4: ");
        int sub4 = sc.nextInt();

        System.out.print("Enter marks of Subject 5: ");
        int sub5 = sc.nextInt();

        // Calculate total
        int total = sub1 + sub2 + sub3 + sub4 + sub5;

        // Calculate percentage
        double percentage = total / 5.0;

        // Grade calculation
        char grade;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 75) {
            grade = 'B';
        } else if (percentage >= 60) {
            grade = 'C';
        } else if (percentage >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Output
        System.out.println("\n----- Result -----");
        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");
        System.out.println("Grade = " + grade);

        sc.close();
    }
}