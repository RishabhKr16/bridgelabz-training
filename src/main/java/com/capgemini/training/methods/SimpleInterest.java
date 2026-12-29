package com.capgemini.training.methods;

import java.util.Scanner;

public class SimpleInterest {
    public double calculateSimpleInterest(double principal, double rate, double time) {
        double interest = principal * rate * time / 100;
        return interest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SimpleInterest calculator = new SimpleInterest();

        System.out.print("Enter Principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter Time: ");
        double time = input.nextDouble();

        double interest = calculator.calculateSimpleInterest(principal, rate, time);

        System.out.println("The Simple Interest is " + interest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);

        input.close();
    }
}
