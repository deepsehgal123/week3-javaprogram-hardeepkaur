package week6javahomework;

import java.util.Scanner;

public class SalarySlip {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Input employee details
            System.out.print("Enter Employee Id: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Basic Salary: ");
            double basicSalary = scanner.nextDouble();

            // Calculate allowances and PF
            double hra = basicSalary * 0.10; // 10%
            double ta = basicSalary * 0.08;  // 8%
            double da = basicSalary * 0.09;  // 9%
            double pf = basicSalary * 0.20;  // 20%

            // Calculate gross salary
            double grossSalary = basicSalary + hra + ta + da - pf;

            // Print salary slip
            System.out.println("_______________________________");
            System.out.println("|         Salary Slip          |");
            System.out.println("|______________________________|");
            System.out.println("| Employee Id   : " + id + " |");
            System.out.println("| Employee Name : " + name + " |");
            System.out.println("|______________________________|");
            System.out.println("| Basic Salary  : " + basicSalary + " |");
            System.out.println("| HRA 10%       : " + hra + " |");
            System.out.println("| TA 8%         : " + ta + " |");
            System.out.println("| DA 9%         : " + da + " |");
            System.out.println("| PF - 20%      : " + pf + " |");
            System.out.println("|______________________________|");
            System.out.println("| Gross Salary  : " + grossSalary + " |");
            System.out.println("|==============================|");

            scanner.close();
        }
    }


