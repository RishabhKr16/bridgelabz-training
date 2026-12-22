
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double weightInPounds;
        double weightInKilograms;
        double conversionFactor;

        conversionFactor = 2.2;

        System.out.print("Enter weight in pounds: ");
        weightInPounds = input.nextDouble();

        weightInKilograms = weightInPounds / conversionFactor;

        System.out.println("The weight of the person in pound is " +
                weightInPounds + " and in kg is " + weightInKilograms);

        input.close();
    }
}
