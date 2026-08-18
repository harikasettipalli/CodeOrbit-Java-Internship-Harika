
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner sc = new Scanner(System.in);

        // Take first number
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        // Take operator
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        // Take second number
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Perform calculation
        try {

            switch (operator) {

                case '+':
                    System.out.println("Result: " + (num1 + num2));
                    break;

                case '-':
                    System.out.println("Result: " + (num1 - num2));
                    break;

                case '*':
                    System.out.println("Result: " + (num1 * num2));
                    break;

                case '/':
                    // Handle division by zero
                    if (num2 == 0) {
                        throw new ArithmeticException("Cannot divide by zero");
                    }

                    System.out.println("Result: " + (num1 / num2));
                    break;

                default:
                    System.out.println("Invalid operator");
            }

        } catch (ArithmeticException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // Close Scanner
        sc.close();
    }
}