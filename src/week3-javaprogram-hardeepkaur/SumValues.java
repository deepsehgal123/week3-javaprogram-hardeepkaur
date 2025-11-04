package week6javahomework;

public class SumValues {

      public static void main(String[] args) {
            // Step 1: Create an array of numbers
            int[] numbers = {5, 10, 15, 20, 25};

            // Step 2: Initialize sum variable
            int sum = 0;

            // Step 3: Loop through the array and add each element to sum
            for (int i = 0; i < numbers.length; i++) {
                sum += numbers[i];
            }

            // Step 4: Print the sum
            System.out.println("Sum of array elements: " + sum);
        }
    }


