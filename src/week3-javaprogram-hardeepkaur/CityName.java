package week6javahomework;

import java.util.Scanner;

public class CityName {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Input a single alphabet
            System.out.print("Enter an alphabet from A to F: ");
            char alphabet = scanner.next().toUpperCase().charAt(0); // convert to uppercase

            String city;

            // Use if-else statements to match city names
            if (alphabet == 'A') {
                city = "Ahmedabad";
            } else if (alphabet == 'B') {
                city = "Bangalore";
            } else if (alphabet == 'C') {
                city = "Chennai";
            } else if (alphabet == 'D') {
                city = "Delhi";
            } else if (alphabet == 'E') {
                city = "Ernakulam";
            } else if (alphabet == 'F') {
                city = "Faridabad";
            } else {
                city = "Invalid entry";
            }

            // Output the result
            System.out.println("City name: " + city);

            scanner.close();
        }
    }


