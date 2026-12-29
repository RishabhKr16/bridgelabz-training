package com.capgemini.training.methods;

import java.util.Scanner;

public class TeamBMI {
    public void calculateBMI(double[][] teamData) {
        for (int i = 0; i < teamData.length; i++) {
            double weight = teamData[i][0];
            double heightInCm = teamData[i][1];
            double heightInMeters = heightInCm / 100;

            teamData[i][2] = weight / Math.pow(heightInMeters, 2);
        }
    }

    public String[] determineBMIStatus(double[][] teamData) {
        String[] statuses = new String[teamData.length];

        for (int i = 0; i < teamData.length; i++) {
            double bmi = teamData[i][2];

            if (bmi < 18.5) {
                statuses[i] = "Underweight";
            } else if (bmi < 25) {
                statuses[i] = "Normal";
            } else if (bmi < 30) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }

        return statuses;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TeamBMI calculator = new TeamBMI();

        int numberOfPersons = 10;
        int numberOfColumns = 3;
        double[][] teamData = new double[numberOfPersons][numberOfColumns];

        for (int i = 0; i < teamData.length; i++) {
            System.out.print("Enter weight in kg for person " + (i + 1) + ": ");
            teamData[i][0] = input.nextDouble();

            System.out.print("Enter height in cm for person " + (i + 1) + ": ");
            teamData[i][1] = input.nextDouble();
        }

        calculator.calculateBMI(teamData);
        String[] statuses = calculator.determineBMIStatus(teamData);

        for (int i = 0; i < teamData.length; i++) {
            System.out.println("Person " + (i + 1)
                    + " Height: " + teamData[i][1] + " cm"
                    + " Weight: " + teamData[i][0] + " kg"
                    + " BMI: " + teamData[i][2]
                    + " Status: " + statuses[i]);
        }

        input.close();
    }
}
