package com.capgemini.training.methods;

import java.util.Scanner;
import java.util.Arrays;

public class QuotientAndRemainder {
    public int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;

        int[] results = {quotient, remainder};
        return results;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        QuotientAndRemainder calculator = new QuotientAndRemainder();

        System.out.print("Enter number: ");
        int number = input.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = input.nextInt();

        if (divisor == 0) {
            System.out.println("Divisor cannot be zero.");
        } else {
            int[] results = calculator.findRemainderAndQuotient(number, divisor);

            System.out.println("Quotient: " + results[0]);
            System.out.println("Remainder: " + results[1]);
        }

        input.close();
    }
}
