package org.studentmngtsys;

public class Student extends Person {
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        super(id, name);
        this.course = course;
        this.marks = marks;
    }


    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }


    @Override
    public void display() {
        System.out.println("Student ID: " + id + ", Name: " + name +
                ", Course: " + course + ", Marks: " + marks);
    }

    public void display(boolean showResult) {
        display();
        if (showResult) {
            System.out.println(marks >= 40 ? "Status: PASS" : "Status: FAIL");
        }
    }
}
