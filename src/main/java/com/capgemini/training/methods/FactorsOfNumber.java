package com.capgemini.training.methods;

import java.util.Scanner;
import java.util.Arrays;

public class FactorsOfNumber {
    public static int[] findFactors(int number) {
        int count = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    public static int calculateSum(int[] factors) {
        int sum = 0;

        for (int factor : factors) {
            sum += factor;
        }

        return sum;
    }

    public static long calculateProduct(int[] factors) {
        long product = 1;

        for (int factor : factors) {
            product *= factor;
        }

        return product;
    }

    public static double calculateSumOfSquares(int[] factors) {
        double sumOfSquares = 0;

        for (int factor : factors) {
            sumOfSquares += Math.pow(factor, 2);
        }

        return sumOfSquares;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Enter a positive number.");
        } else {
            int[] factors = findFactors(number);

            System.out.println("Factors: " + Arrays.toString(factors));
            System.out.println("Sum of Factors: " + calculateSum(factors));
            System.out.println("Product of Factors: " + calculateProduct(factors));
            System.out.println("Sum of Squares: " + calculateSumOfSquares(factors));
        }

        input.close();
    }
}
