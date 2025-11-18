package org.studentmngtsys;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentDatabase implements DatabaseOperations {

    Scanner sc = new Scanner(System.in);
    ArrayList<Student> list = new ArrayList<>();

    @Override
    public void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        list.add(new Student(id, name, course, marks));
        System.out.println("Student Added Successfully!\n");
    }

    @Override
    public void updateStudent() {
        System.out.print("Enter ID to Update: ");
        int id = sc.nextInt();

        for (Student s : list) {
            if (s.id == id) {
                sc.nextLine();
                System.out.print("Enter New Course: ");
                s.setCourse(sc.nextLine());

                System.out.print("Enter New Marks: ");
                s.setMarks(sc.nextDouble());

                System.out.println("Updated Successfully!\n");
                return;
            }
        }
        System.out.println("Student Not Found!\n");
    }

    @Override
    public void deleteStudent() {
        System.out.print("Enter ID to Delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id == id) {
                list.remove(i);   // ← removes by index
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    @Override
    public void viewStudents() {
        if (list.isEmpty()) {
            System.out.println("No Student Records Found!\n");
            return;
        }
        for (Student s : list) {
            s.display(true);  // using overloaded method
            System.out.println("-----------------------------");
        }
    }
}
