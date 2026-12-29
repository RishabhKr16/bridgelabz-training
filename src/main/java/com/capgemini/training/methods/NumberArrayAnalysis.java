package com.capgemini.training.methods;

import java.util.Scanner;

public class NumberArrayAnalysis {
    public boolean isPositive(int number) {
        return number > 0;
    }

    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    public int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NumberArrayAnalysis calculator = new NumberArrayAnalysis();

        int numberCount = 5;
        int[] numbers = new int[numberCount];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();

            if (calculator.isPositive(numbers[i])) {
                if (calculator.isEven(numbers[i])) {
                    System.out.println("Positive Even");
                } else {
                    System.out.println("Positive Odd");
                }
            } else if (numbers[i] < 0) {
                System.out.println("Negative Number");
            } else {
                System.out.println("Zero");
            }
        }

        int comparison = calculator.compare(numbers[0], numbers[numbers.length - 1]);

        if (comparison == 1) {
            System.out.println("First element is greater than last element.");
        } else if (comparison == 0) {
            System.out.println("First and last elements are equal.");
        } else {
            System.out.println("First element is less than last element.");
        }

        input.close();
    }
}
