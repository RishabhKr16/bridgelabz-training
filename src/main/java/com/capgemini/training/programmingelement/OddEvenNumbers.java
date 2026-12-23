package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        for (int i = 1; i <= number; i++) System.out.println(i + (i % 2 == 0 ? " is even" : " is odd"));
    }
}
