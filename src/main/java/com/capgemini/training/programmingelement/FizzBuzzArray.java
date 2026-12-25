package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate the input.
        if (number < 1) {
            System.out.println("Invalid input.");
            input.close();
            return;
        }

        String[] results = new String[number + 1];

        // Store FizzBuzz results from zero through the entered number.
        for (int i = 0; i < results.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display each result with its array position.
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }
        input.close();
    }
}