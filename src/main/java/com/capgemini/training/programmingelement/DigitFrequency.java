package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String number = input.next().replace("-", "");
        int[] digits = new int[number.length()];
        int[] frequency = new int[10];

        for (int i = 0; i < number.length(); i++) {
            digits[i] = number.charAt(i) - '0';
            frequency[digits[i]]++;
        }

        for (int i = 0; i < 10; i++)
            if (frequency[i] > 0) System.out.println(i + " occurs " + frequency[i] + " time(s)");
        input.close();
    }
}