package com.capgemini.training.programmingelement;
import java.util.Scanner;

public class KmToMilesUserInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double distanceInKm = input.nextDouble();

        double kmPerMile = 1.6;
        double distanceInMiles = distanceInKm / kmPerMile;

        System.out.println("The total miles is " + distanceInMiles);

        input.close();
    }
}
