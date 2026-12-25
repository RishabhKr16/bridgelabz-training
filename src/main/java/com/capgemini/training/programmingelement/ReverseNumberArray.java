package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class ReverseNumberArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String value = input.next().replace("-", "");
        int[] digits = new int[value.length()];
        int[] reversed = new int[value.length()];

        for (int i = 0; i < value.length(); i++) digits[i] = value.charAt(i) - '0';
        for (int i = 0; i < digits.length; i++) reversed[i] = digits[digits.length - 1 - i];

        System.out.print("Reversed digits: ");
        for (int digit : reversed) System.out.print(digit);
        System.out.println();
        input.close();
    }
}