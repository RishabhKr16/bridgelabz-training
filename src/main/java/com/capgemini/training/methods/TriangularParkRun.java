package com.capgemini.training.methods;

import java.util.Scanner;

public class TriangularParkRun {
    public double calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        double distance = 5000;
        double rounds = Math.ceil(distance / perimeter);
        return rounds;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TriangularParkRun calculator = new TriangularParkRun();

        System.out.print("Enter first side in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = input.nextDouble();

        double rounds = calculator.calculateRounds(side1, side2, side3);

        System.out.println("Rounds required to complete 5 km: " + rounds);

        input.close();
    }
}
