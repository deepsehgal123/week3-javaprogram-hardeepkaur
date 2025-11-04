package week6javahomework;

import java.util.Arrays;

public class ArrayExample {

        public static void main(String[] args) {

            // 1️⃣ Numeric array
            int[] numbers = {5, 2, 9, 1, 7};
            System.out.println("Original numeric array: " + Arrays.toString(numbers));

            // Sort numeric array
            Arrays.sort(numbers);
            System.out.println("Sorted numeric array: " + Arrays.toString(numbers));

            // 2️⃣ String array
            String[] names = {"John", "Alice", "Bob", "Diana"};
            System.out.println("\nOriginal string array: " + Arrays.toString(names));

            // Sort string array
            Arrays.sort(names);
            System.out.println("Sorted string array: " + Arrays.toString(names));
        }
    }


