package com.capgemini.training.methods;

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public int calculateSum(int number) {
        int sum = 0;

        for (int i = 1; i <= number; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SumOfNaturalNumbers calculator = new SumOfNaturalNumbers();

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        int sum = calculator.calculateSum(number);

        System.out.println("Sum of Natural Numbers: " + sum);

        input.close();
    }
}
