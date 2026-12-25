package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int[] results = new int[10];

        // Store the products from 1 through 10.
        for (int i = 0; i < results.length; i++) {
            results[i] = number * (i + 1);
        }

        // Display the multiplication table.
        for (int i = 0; i < results.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + results[i]);
        }
        input.close();
    }
}