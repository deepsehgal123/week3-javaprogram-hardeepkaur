package week6javahomework;

import java.util.Scanner;

public class OddEvenTernary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number");
        int number = scanner.nextInt();
        // check is the number is even or odd using ternary opertaor
        String result =(number % 2 == 0) ? "Even" : "Odd";
        // print the result
        System.out.println("The number" + number+ " is " + result + ".");

        scanner.close();

    }
}
