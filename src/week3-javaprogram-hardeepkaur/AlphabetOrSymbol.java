package week6javahomework;

import java.util.Scanner;

public class AlphabetOrSymbol {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Step 1: Ask user for a character
            System.out.print("Enter any character: ");
            char ch = scanner.next().charAt(0);

            // Step 2: Check if it's a letter, number, or symbol
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                System.out.println(ch + " is an Alphabet.");
            } else if (ch >= '0' && ch <= '9') {
                System.out.println(ch + " is a Number.");
            } else {
                System.out.println(ch + " is a Symbol.");
            }

            scanner.close();
        }
    }


