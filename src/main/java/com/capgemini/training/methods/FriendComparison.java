package com.capgemini.training.methods;

import java.util.Scanner;

public class FriendComparison {
    public int findYoungestIndex(int[] ages) {
        int youngestIndex = 0;

        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
        }

        return youngestIndex;
    }

    public int findTallestIndex(double[] heights) {
        int tallestIndex = 0;

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        return tallestIndex;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        FriendComparison calculator = new FriendComparison();

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = input.nextInt();

            System.out.print("Enter height of " + names[i] + " in cm: ");
            heights[i] = input.nextDouble();
        }

        int youngestIndex = calculator.findYoungestIndex(ages);
        int tallestIndex = calculator.findTallestIndex(heights);

        System.out.println("Youngest Friend: " + names[youngestIndex]);
        System.out.println("Tallest Friend: " + names[tallestIndex]);

        input.close();
    }
}
