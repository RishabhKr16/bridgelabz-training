package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class PowerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int number = sc.nextInt();
        System.out.print("Enter non-negative power: ");
        int power = sc.nextInt();
        if (number < 1 || power < 0) { System.out.println("Invalid input"); return; }
        int result = 1, counter = 0;
        while (counter != power) { result *= number; counter++; }
        System.out.println("Result: " + result);
    }
}
