package com.capgemini.training.programmingelement;
public class EarthVolume {
    public static void main(String[] args) {
        double radiusInKm = 6378;
        double kmToMiles = 0.621371;

        double radiusInMiles = radiusInKm * kmToMiles;

        double volumeInKm = (4.0 / 3.0) * Math.PI
                * Math.pow(radiusInKm, 3);

        double volumeInMiles = (4.0 / 3.0) * Math.PI
                * Math.pow(radiusInMiles, 3);

        System.out.println("The volume of Earth in cubic kilometers is "
                + volumeInKm);
        System.out.println("The volume of Earth in cubic miles is "
                + volumeInMiles);
    }
}