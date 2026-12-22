package com.capgemini.training.programmingelement;
import java.util.Scanner;

public class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your height in centimeters: ");
        double heightInCm = input.nextDouble();

        double inchesPerCm = 1 / 2.54;
        double totalInches = heightInCm * inchesPerCm;

        int feet = (int) (totalInches / 12);
        double remainingInches = totalInches % 12;

        System.out.println("Your height in feet is " + feet
                + " feet and " + remainingInches + " inches");

        input.close();
    }
}
