package com.capgemini.training.methods;

import java.util.Scanner;
import java.util.Arrays;

public class SmallestAndLargest {
    public int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = Math.min(number1, Math.min(number2, number3));
        int largest = Math.max(number1, Math.max(number2, number3));

        int[] results = {smallest, largest};
        return results;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SmallestAndLargest calculator = new SmallestAndLargest();

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        int[] results = calculator.findSmallestAndLargest(number1, number2, number3);

        System.out.println("Smallest and Largest: " + Arrays.toString(results));

        input.close();
    }
}
