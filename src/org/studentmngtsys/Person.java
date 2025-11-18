package org.studentmngtsys;

public class Person {
    protected String name;
    protected int id;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

}
