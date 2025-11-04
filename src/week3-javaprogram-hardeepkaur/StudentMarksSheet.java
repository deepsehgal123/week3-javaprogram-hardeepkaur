package week6javahomework;

import java.util.Scanner;

public class StudentMarksSheet {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Input student details
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Roll Number: ");
            int rollNo = scanner.nextInt();

            // Input marks for three subjects
            System.out.print("Enter Math marks (0-100): ");
            int math = scanner.nextInt();
            if (math < 0 || math > 100) {
                System.out.println("Invalid Input, Marks should be between 0 to 100");
                return;
            }

            System.out.print("Enter Science marks (0-100): ");
            int science = scanner.nextInt();
            if (science < 0 || science > 100) {
                System.out.println("Invalid Input, Marks should be between 0 to 100");
                return;
            }

            System.out.print("Enter English marks (0-100): ");
            int english = scanner.nextInt();
            if (english < 0 || english > 100) {
                System.out.println("Invalid Input, Marks should be between 0 to 100");
                return;
            }

            // Calculate total and percentage
            int total = math + science + english;
            double percentage = (total / 300.0) * 100;

            // Determine result (Pass/Fail)
            String result = (percentage >= 35) ? "Pass" : "Fail";

            // Determine grade
            String grade;
            if (percentage >= 80) {
                grade = "A+";
            } else if (percentage >= 60) {
                grade = "A";
            } else if (percentage >= 50) {
                grade = "B";
            } else if (percentage >= 35) {
                grade = "C";
            } else {
                grade = "-";
            }

            // Print the Mark Sheet
            System.out.println("_______________________________");
            System.out.println("|          Mark Sheet          |");
            System.out.println("|_____________________________|");
            System.out.println("| Name      : " + name);
            System.out.println("| Roll No   : " + rollNo);
            System.out.println("|_____________________________|");
            System.out.println("| Subjects : Marks             |");
            System.out.println("|_____________________________|");
            System.out.println("| Math     : " + math);
            System.out.println("| Science  : " + science);
            System.out.println("| English  : " + english);
            System.out.println("|_____________________________|");
            System.out.println("| Total    : " + total);
            System.out.println("|_____________________________|");
            System.out.println("| Percentage : " + percentage);
            System.out.println("| Result     : " + result);
            System.out.println("| Grade      : " + grade);
            System.out.println("|_____________________________|");

            scanner.close();
        }
    }


