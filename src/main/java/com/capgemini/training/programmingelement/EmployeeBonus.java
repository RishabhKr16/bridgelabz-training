package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] employeeData = new double[10][2];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];
        double totalBonus = 0, totalOldSalary = 0, totalNewSalary = 0;

        for (int i = 0; i < 10; i++) {
            while (true) {
                System.out.print("Enter salary for employee " + (i + 1) + ": ");
                double salary = input.nextDouble();
                System.out.print("Enter years of service for employee " + (i + 1) + ": ");
                double years = input.nextDouble();
                if (salary > 0 && years >= 0) {
                    employeeData[i][0] = salary;
                    employeeData[i][1] = years;
                    break;
                }
                System.out.println("Invalid input. Salary must be positive and service years non-negative.");
            }
        }

        for (int i = 0; i < 10; i++) {
            bonus[i] = employeeData[i][0] * (employeeData[i][1] > 5 ? 0.05 : 0.02);
            newSalary[i] = employeeData[i][0] + bonus[i];
            totalBonus += bonus[i];
            totalOldSalary += employeeData[i][0];
            totalNewSalary += newSalary[i];
        }

        System.out.printf("Total bonus payout: %.2f%n", totalBonus);
        System.out.printf("Total old salary: %.2f%n", totalOldSalary);
        System.out.printf("Total new salary: %.2f%n", totalNewSalary);
        input.close();
    }
}