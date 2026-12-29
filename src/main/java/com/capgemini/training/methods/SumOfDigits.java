package com.capgemini.training.methods;

import java.util.Arrays;

public class SumOfDigits {
    public int get4DigitRandomNumber() {
        int minimum = 1000;
        int range = 9000;
        return (int) (Math.random() * range) + minimum;
    }

    public int countDigits(int number) {
        int count = 0;
        int temp = number;

        while (temp > 0) {
            count++;
            temp /= 10;
        }
        return count;
    }

    public int[] getDigits(int number, int count) {
        int[] digits = new int[count];
        int temp = number;

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        return digits;
    }

    public int sumArray(int[] array) {
        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        SumOfDigits calculator = new SumOfDigits();
        int number = calculator.get4DigitRandomNumber();
        int count = calculator.countDigits(number);
        int[] digits = calculator.getDigits(number, count);
        int sum = calculator.sumArray(digits);

        System.out.println("Random Number: " + number);
        System.out.println("Digit Count: " + count);
        System.out.println("Digits: " + Arrays.toString(digits));
        System.out.println("Sum of Digits: " + sum);
    }
}
