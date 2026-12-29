package com.capgemini.training.methods;

import java.util.Scanner;

public class RecursiveNaturalSum {
    public long calculateRecursiveSum(int number) {
        if (number <= 1) {
            return number;
        }

        return number + calculateRecursiveSum(number - 1);
    }

    public long calculateFormulaSum(int number) {
        long sum = (long) number * (number + 1) / 2;
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RecursiveNaturalSum calculator = new RecursiveNaturalSum();

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid input. Enter a natural number.");
        } else {
            long recursiveSum = calculator.calculateRecursiveSum(number);
            long formulaSum = calculator.calculateFormulaSum(number);

            System.out.println("Recursive Sum: " + recursiveSum);
            System.out.println("Formula Sum: " + formulaSum);
            System.out.println("Both results are equal: " + (recursiveSum == formulaSum));
        }

        input.close();
    }
}
