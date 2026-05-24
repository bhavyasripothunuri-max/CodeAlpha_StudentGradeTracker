import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter number of students: ");
        n = sc.nextInt();

        String[] names = new String[n];
        int[] marks = new int[n];

        // Input student details
        for(int i = 0; i < n; i++) {

            sc.nextLine(); // clear buffer

            System.out.print("\nEnter student name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }

        // Display student details with grades
        System.out.println("\n--- Student Report ---");

        for(int i = 0; i < n; i++) {

            String grade;

            if(marks[i] >= 90) {
                grade = "A";
            }
            else if(marks[i] >= 75) {
                grade = "B";
            }
            else if(marks[i] >= 50) {
                grade = "C";
            }
            else {
                grade = "Fail";
            }

            System.out.println(names[i] + " : " + marks[i] + " Grade: " + grade);
        }

        // Calculate average, highest and lowest

        int total = 0;
        int highest = marks[0];
        int lowest = marks[0];

        for(int i = 0; i < n; i++) {

            total += marks[i];

            if(marks[i] > highest) {
                highest = marks[i];
            }

            if(marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = (double) total / n;

        // Display summary
        System.out.println("\n--- Summary ---");
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    }
}