
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class TriangularPark {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double side1;
        double side2;
        double side3;
        double perimeter;
        double totalDistance;
        double rounds;

        totalDistance = 5000;

        System.out.print("Enter first side in meters: ");
        side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        side3 = input.nextDouble();

        perimeter = side1 + side2 + side3;
        rounds = totalDistance / perimeter;

        System.out.println("The total number of rounds the athlete will run is " +
                rounds + " to complete 5 km");

        input.close();
    }
}
