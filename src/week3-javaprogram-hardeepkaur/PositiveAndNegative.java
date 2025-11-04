package week6javahomework;

import java.util.Scanner;

public class PositiveAndNegative {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Step 1: Input a number
            System.out.print("Enter a number: ");
            double number = scanner.nextDouble();

            // Step 2: Check if number is positive, negative, or zero
            if (number > 0) {
                System.out.println("POSITIVE");
            } else if (number < 0) {
                System.out.println("NEGATIVE");
            } else {
                System.out.println("ZERO");
            }

            scanner.close();
        }
    }



