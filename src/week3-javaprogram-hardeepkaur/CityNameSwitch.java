package week6javahomework;

import java.util.Scanner;

public class CityNameSwitch {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Ask user to enter an alphabet
            System.out.print("Enter an alphabet from A to F: ");
            char alphabet = scanner.next().toUpperCase().charAt(0);

            // Use switch statement to match city names
            switch (alphabet) {
                case 'A':
                    System.out.println("City name: Ahmedabad");
                    break;

                case 'B':
                    System.out.println("City name: Bangalore");
                    break;

                case 'C':
                    System.out.println("City name: Chennai");
                    break;

                case 'D':
                    System.out.println("City name: Delhi");
                    break;

                case 'E':
                    System.out.println("City name: Ernakulam");
                    break;

                case 'F':
                    System.out.println("City name: Faridabad");
                    break;

                default:
                    System.out.println("Invalid entry");
                    break;
            }

            scanner.close();
        }
    }


