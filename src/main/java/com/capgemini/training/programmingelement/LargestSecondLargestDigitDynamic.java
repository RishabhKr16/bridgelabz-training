package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class LargestSecondLargestDigitDynamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long number = Math.abs(input.nextLong());
        int maxDigit = 10, index = 0;
        int[] digits = new int[maxDigit];

        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                System.arraycopy(digits, 0, temp, 0, digits.length);
                digits = temp;
            }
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