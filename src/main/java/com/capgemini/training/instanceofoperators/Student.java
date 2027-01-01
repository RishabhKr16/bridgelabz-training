package com.capgemini.training.instanceofoperators;

class Student {
    private static String universityName = "ABC University";
    private static int totalStudents = 0;

    private String name;
    private final int rollNumber;
    private String grade;

    public Student(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        totalStudents++;
    }

    public void updateGrade(String grade) {
        this.grade = grade;
    }

    public void displayDetails() {
        System.out.println("University: " + universityName);
        System.out.println("Name: " + name);
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Grade: " + grade);
    }

    public static void displayTotalStudents() {
        System.out.println("Total students: " + totalStudents);
    }
}

class StudentDemo {
    public static void main(String[] args) {
        Object obj = new Student("Neha", 21, "A");

        if (obj instanceof Student) {
            Student student = (Student) obj;
            student.displayDetails();
            student.updateGrade("A+");
            System.out.println("Updated grade:");
            student.displayDetails();
        }

        Student.displayTotalStudents();
    }
}
