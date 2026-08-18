import java.util.ArrayList;
import java.util.Scanner;

public class GradeSystem {

    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // ArrayLists to store student names and marks
        ArrayList<String> names = new ArrayList<String>();
        ArrayList<Double> marks = new ArrayList<Double>();

        // Get number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Get student names and marks
        for (int i = 0; i < n; i++) {

            System.out.print("Enter name: ");
            names.add(sc.next());

            System.out.print("Enter marks: ");
            marks.add(sc.nextDouble());
        }

        // Calculate average, highest and lowest marks
        double sum = 0;
        double highest = marks.get(0);
        double lowest = marks.get(0);

        for (double mark : marks) {

            sum = sum + mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        double average = sum / n;

        // Display formatted student report
        System.out.println("\n========== STUDENT REPORT ==========");

        for (int i = 0; i < n; i++) {

            System.out.println(
                "Student: " + names.get(i)
                + " | Marks: " + marks.get(i)
            );
        }

        System.out.println("------------------------------------");
        System.out.println("Average: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.println("====================================");

        // Close Scanner
        sc.close();
    }
}
