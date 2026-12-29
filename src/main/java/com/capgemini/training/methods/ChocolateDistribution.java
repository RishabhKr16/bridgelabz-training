package com.capgemini.training.methods;

import java.util.Scanner;

public class ChocolateDistribution {
    public int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;

        int[] results = {quotient, remainder};
        return results;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ChocolateDistribution calculator = new ChocolateDistribution();

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        if (numberOfChildren <= 0) {
            System.out.println("Number of children must be positive.");
        } else {
            int[] results = calculator.findRemainderAndQuotient(
                    numberOfChocolates, numberOfChildren);

            System.out.println("Chocolates per child: " + results[0]);
            System.out.println("Remaining chocolates: " + results[1]);
        }

        input.close();
    }
}
