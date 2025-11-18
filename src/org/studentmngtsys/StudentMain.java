package org.studentmngtsys;

import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDatabase db = new StudentDatabase();

        while (true) {
            System.out.println("\n==== STUDENT DATABASE SYSTEM ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: db.addStudent();
                    break;
                case 2: db.viewStudents();
                    break;
                case 3: db.updateStudent();
                    break;
                case 4: db.deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting... Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }

    }

}
