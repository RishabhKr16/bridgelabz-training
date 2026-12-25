package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class BMIReport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();
        while (number <= 0) {
            System.out.print("Enter a positive count: ");
            number = input.nextInt();
        }

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] status = new String[number];

        for (int i = 0; i < number; i++) {
            do {
                System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
                weight[i] = input.nextDouble();
            } while (weight[i] <= 0);
            do {
                System.out.print("Enter height (m) for person " + (i + 1) + ": ");
                height[i] = input.nextDouble();
            } while (height[i] <= 0);
            bmi[i] = weight[i] / (height[i] * height[i]);
            status[i] = "Use the BMI status table supplied in instructions";
        }

        for (int i = 0; i < number; i++)
            System.out.printf("Person %d: Height=%.2f m, Weight=%.2f kg, BMI=%.2f, Status=%s%n",
                    i + 1, height[i], weight[i], bmi[i], status[i]);
        input.close();
    }
}