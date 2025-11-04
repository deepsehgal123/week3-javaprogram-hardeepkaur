package week6javahomework;

import java.util.Scanner;

public class Calculator {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Step 1: Take two numbers as input
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            // Step 2: Ask for an operation symbol
            System.out.print("Enter an operator (+, -, *, /): ");
            char operator = scanner.next().charAt(0);

            double result;

            // Step 3: Use if-else to perform the correct operation
            if (operator == '+') {
                result = num1 + num2;
                System.out.println("Addition: " + result);
            } else if (operator == '-') {
                result = num1 - num2;
                System.out.println("Subtraction: " + result);
            } else if (operator == '*') {
                result = num1 * num2;
                System.out.println("Multiplication: " + result);
            } else if (operator == '/') {
                if (num2 != 0) {  // avoid dividing by zero
                    result = num1 / num2;
                    System.out.println("Division: " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
            } else {
                System.out.println("Invalid operator! Please enter +, -, *, or /.");
            }

            scanner.close();
        }
    }


