
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double principal;
        double rate;
        double time;
        double simpleInterest;
        double percentage;

        percentage = 100.0;

        System.out.print("Enter principal amount in INR: ");
        principal = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        rate = input.nextDouble();

        System.out.print("Enter time in years: ");
        time = input.nextDouble();

        simpleInterest = principal * rate * time / percentage;

        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);

        input.close();
    }
}
