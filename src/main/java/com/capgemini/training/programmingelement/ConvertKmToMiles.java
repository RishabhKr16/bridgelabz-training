package com.capgemini.training.programmingelement;
public class ConvertKmToMiles {
    public static void main(String[] args) {
        // Declare variables
        double distanceInKm = 10.8;
        double milesPerKm = 1.6;

        // Calculate distance in miles
        double distanceInMiles = distanceInKm * milesPerKm;

        // Display the result
        System.out.println("The distance " + distanceInKm
                + " km in miles is " + distanceInMiles);
    }
}