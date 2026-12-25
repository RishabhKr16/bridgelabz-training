package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int[] results = new int[4];

        // Store products for multipliers 6 through 9.
        for (int i = 0; i < results.length; i++) {
            results[i] = number * (i + 6);
        }

        // Print the stored results.
        for (int i = 0; i < results.length; i++) {
            System.out.println(number + " * " + (i + 6) + " = " + results[i]);
        }
        input.close();
    }
}