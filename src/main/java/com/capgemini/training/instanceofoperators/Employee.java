package com.capgemini.training.instanceofoperators;

class Employee {
    private static String companyName = "Tech Solutions";
    private static int totalEmployees = 0;

    private String name;
    private final int id;
    private String designation;

    public Employee(String name, int id, String designation) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        totalEmployees++;
    }

    public void displayDetails() {
        System.out.println("Company: " + companyName);
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Designation: " + designation);
    }

    public static void displayTotalEmployees() {
        System.out.println("Total employees: " + totalEmployees);
    }
}

class EmployeeDemo {
    public static void main(String[] args) {
        Object obj = new Employee("Riya", 101, "Developer");

        if (obj instanceof Employee) {
            Employee employee = (Employee) obj;
            employee.displayDetails();
        }

        Employee.displayTotalEmployees();
    }
}
