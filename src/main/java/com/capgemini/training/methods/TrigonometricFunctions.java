package com.capgemini.training.methods;

import java.util.Scanner;

public class TrigonometricFunctions {
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);

        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        double[] results = {sine, cosine, tangent};
        return results;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TrigonometricFunctions calculator = new TrigonometricFunctions();

        System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();

        double[] results = calculator.calculateTrigonometricFunctions(angle);

        System.out.println("Sine: " + results[0]);
        System.out.println("Cosine: " + results[1]);
        System.out.println("Tangent: " + results[2]);

        input.close();
    }
}
