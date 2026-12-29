package com.capgemini.training.methods;

import java.util.Scanner;

public class LeapYear {
    public boolean isLeapYear(int year) {
        boolean isLeap = (year % 4 == 0 && year % 100 != 0)
                || year % 400 == 0;

        return isLeap;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LeapYear calculator = new LeapYear();

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        if (year < 1582) {
            System.out.println("Year must be 1582 or greater.");
        } else if (calculator.isLeapYear(year)) {
            System.out.println("The Year is a Leap Year");
        } else {
            System.out.println("The Year is not a Leap Year");
        }

        input.close();
    }
}
