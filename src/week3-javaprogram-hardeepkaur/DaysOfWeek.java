package week6javahomework;

import java.util.Scanner;

public class DaysOfWeek {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Step 1: Ask user to enter a number
            System.out.print("Enter a number (1 to 7): ");
            int day = scanner.nextInt();

            // Step 2: Use switch statement to match day names
            switch (day) {
                case 1:
                    System.out.println("MONDAY");
                    break;
                case 2:
                    System.out.println("TUESDAY");
                    break;
                case 3:
                    System.out.println("WEDNESDAY");
                    break;
                case 4:
                    System.out.println("THURSDAY");
                    break;
                case 5:
                    System.out.println("FRIDAY");
                    break;
                case 6:
                    System.out.println("SATURDAY");
                    break;
                case 7:
                    System.out.println("SUNDAY");
                    break;
                default:
                    System.out.println("Week contains 1 to 7 days");
                    break;
            }

            scanner.close();
        }
    }


