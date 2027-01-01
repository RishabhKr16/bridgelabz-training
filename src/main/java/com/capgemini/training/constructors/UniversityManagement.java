package com.capgemini.training.constructors;

class Student {
    public int rollNumber;
    protected String name;
    private double cgpa;

    public Student(int rollNumber, String name, double cgpa) {
        this.rollNumber = rollNumber;
        this.name = name;
        setCgpa(cgpa);
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0 && cgpa <= 10) {
            this.cgpa = cgpa;
        }
    }
}

class PostgraduateStudent extends Student {
    public PostgraduateStudent(int rollNumber, String name, double cgpa) {
        super(rollNumber, name, cgpa);
    }

    public void displayDetails() {
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + getCgpa());
    }
}

public class UniversityManagement {
    public static void main(String[] args) {
        PostgraduateStudent s = new PostgraduateStudent(101, "Aarav", 8.7);
        s.displayDetails();
        s.setCgpa(9.1);
        System.out.println("Updated CGPA: " + s.getCgpa());
    }
}