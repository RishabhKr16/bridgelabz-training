
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name;
        String fromCity;
        String viaCity;
        String toCity;

        double distanceFromToVia;
        double distanceViaToFinalCity;
        double totalDistance;

        int hoursFromToVia;
        int minutesFromToVia;
        int hoursViaToFinalCity;
        int minutesViaToFinalCity;
        int timeFromToVia;
        int timeViaToFinalCity;
        int totalTime;
        int totalHours;
        int remainingMinutes;

        System.out.print("Enter name of traveler: ");
        name = input.nextLine();

        System.out.print("Enter starting city: ");
        fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " in miles: ");
        distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " in miles: ");
        distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter hours from " + fromCity + " to " + viaCity + ": ");
        hoursFromToVia = input.nextInt();

        System.out.print("Enter minutes from " + fromCity + " to " + viaCity + ": ");
        minutesFromToVia = input.nextInt();

        System.out.print("Enter hours from " + viaCity + " to " + toCity + ": ");
        hoursViaToFinalCity = input.nextInt();

        System.out.print("Enter minutes from " + viaCity + " to " + toCity + ": ");
        minutesViaToFinalCity = input.nextInt();

        timeFromToVia = hoursFromToVia * 60 + minutesFromToVia;
        timeViaToFinalCity = hoursViaToFinalCity * 60 + minutesViaToFinalCity;

        totalDistance = distanceFromToVia + distanceViaToFinalCity;
        totalTime = timeFromToVia + timeViaToFinalCity;

        totalHours = totalTime / 60;
        remainingMinutes = totalTime % 60;

        System.out.println("The total distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + totalDistance +
                " miles and the total time taken is " +
                totalHours + " hours and " + remainingMinutes + " minutes");

        input.close();
    }
}
