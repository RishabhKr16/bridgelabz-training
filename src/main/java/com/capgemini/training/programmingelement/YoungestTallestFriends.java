package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class YoungestTallestFriends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < 3; i++) {
            do {
                System.out.print("Enter age of " + names[i] + ": ");
                ages[i] = input.nextInt();
            } while (ages[i] <= 0);
            do {
                System.out.print("Enter height of " + names[i] + " in cm: ");
                heights[i] = input.nextDouble();
            } while (heights[i] <= 0);
        }

        int youngest = 0, tallest = 0;
        for (int i = 1; i < 3; i++) {
            if (ages[i] < ages[youngest]) youngest = i;
            if (heights[i] > heights[tallest]) tallest = i;
        }
        System.out.println("Youngest friend: " + names[youngest]);
        System.out.println("Tallest friend: " + names[tallest]);
        input.close();
    }
}