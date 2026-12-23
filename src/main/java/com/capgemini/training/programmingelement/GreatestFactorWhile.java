package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        int greatestFactor = 1, counter = number - 1;
        while (counter >= 1) {
            if (number % counter == 0) { greatestFactor = counter; break; }
            counter--;
        }
        System.out.println("Greatest factor: " + greatestFactor);
    }
}
