package week6javahomework;

import java.util.Scanner;

public class salesCommission {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Input details
            System.out.print("Enter Sales ID: ");
            int salesId = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.print("Enter Seller's Name: ");
            String sellerName = scanner.nextLine();

            System.out.print("Enter Sales Amount: ");
            double salesAmount = scanner.nextDouble();

            System.out.print("Enter Basic Salary: ");
            double basicSalary = scanner.nextDouble();

            double commission = 0;

            // Determine commission based on sales amount
            if (salesAmount >= 50000) {
                commission = salesAmount * 0.35;
            } else if (salesAmount >= 30000) {
                commission = salesAmount * 0.20;
            } else if (salesAmount >= 20000) {
                commission = salesAmount * 0.10;
            } else if (salesAmount >= 10000) {
                commission = salesAmount * 0.05;
            } else {
                commission = salesAmount * 0.02;
            }

            // Output results
            System.out.println("\n----- Sales Commission Report -----");
            System.out.println("Sales ID       : " + salesId);
            System.out.println("Seller's Name  : " + sellerName);
            System.out.println("Sales Amount   : $" + salesAmount);
            System.out.println("Basic Salary   : $" + basicSalary);
            System.out.println("Commission     : $" + commission);
            System.out.println("-----------------------------------");

            scanner.close();
        }
    }


