package org.studentmngtsys;

public class Teacher extends Person{

    private String subject;

    public Teacher(int id, String name, String subject) {
        super(id, name);
        this.subject = subject;
    }

    @Override
    public void display() {
        System.out.println("Teacher ID: " + id + ", Name: " + name +
                ", Subject: " + subject);
    }

}
