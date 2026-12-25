package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class BMIMultidimensionalArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();
        while (number <= 0) {
            System.out.print("Enter a positive count: ");
            number = input.nextInt();
        }

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            do {
                System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
                personData[i][0] = input.nextDouble();
            } while (personData[i][0] <= 0);
            do {
                System.out.print("Enter height (m) for person " + (i + 1) + ": ");
                personData[i][1] = input.nextDouble();
            } while (personData[i][1] <= 0);
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            weightStatus[i] = "Use the BMI status table supplied in instructions";
        }

        for (int i = 0; i < number; i++)
            System.out.printf("Person %d: Height=%.2f m, Weight=%.2f kg, BMI=%.2f, Status=%s%n",
                    i + 1, personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        input.close();
    }
}