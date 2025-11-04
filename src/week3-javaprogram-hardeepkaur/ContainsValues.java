package week6javahomework;

import java.util.Scanner;

public class ContainsValues {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Step 1: Create an array
            int[] numbers = {5, 10, 15, 20, 25};

            // Step 2: Ask the user to enter a value to search
            System.out.print("Enter a number to search in the array: ");
            int value = scanner.nextInt();

            // Step 3: Initialize a flag to check if value exists
            boolean found = false;

            // Step 4: Loop through the array
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] == value) {
                    found = true;
                    break; // exit the loop if found
                }
            }

            // Step 5: Print the result
            if (found) {
                System.out.println(value + " is present in the array.");
            } else {
                System.out.println(value + " is not present in the array.");
            }

            scanner.close();
        }
    }



