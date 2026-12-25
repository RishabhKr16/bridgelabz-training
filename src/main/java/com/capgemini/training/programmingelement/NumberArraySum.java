package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class NumberArraySum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        // Accept positive values until zero, a negative value, or capacity is reached.
        while (true) {
            if (index == numbers.length) {
                System.out.println("Array capacity reached.");
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double value = input.nextDouble();
            if (value <= 0) {
                break;
            }
            numbers[index] = value;
            index++;
        }

        // Add and display the entered values.
        System.out.print("Numbers: ");
        for (int i = 0; i < index; i++) {
            System.out.print(numbers[i] + " ");
            total += numbers[i];
        }
        System.out.println("\nSum = " + total);
        input.close();
    }
}