package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class LargestSecondLargestDigitFixed {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long number = Math.abs(input.nextLong());
        int maxDigit = 10, index = 0;
        int[] digits = new int[maxDigit];

        while (number != 0 && index < maxDigit) {
            digits[index++] = (int) (number % 10);
            number /= 10;
        }

        int largest = -1, secondLargest = -1;
        for (int i = 0; i < index; i++) {
            int digit = digits[i];
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }
        if (index == 0) largest = secondLargest = 0;
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest distinct digit: " + (secondLargest < 0 ? "Not available" : secondLargest));
        input.close();
    }
}