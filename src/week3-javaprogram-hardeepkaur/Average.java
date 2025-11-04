package week6javahomework;

public class Average {


    public static void main(String[] args) {
        // Step 1: Create an array of numbers
        int[] numbers = {10, 20, 30, 40, 50};

        // Step 2: Initialize sum variable
        int sum = 0;

        // Step 3: Loop through the array to calculate sum
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Step 4: Calculate average
        double average = (double) sum / numbers.length;

        // Step 5: Print the average
        System.out.println("Average of array elements: " + average);
    }
}

