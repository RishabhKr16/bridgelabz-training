package com.capgemini.training.strings;
import java.util.Scanner;
public class NumberFormatExceptionDemo {
    public static void generateException(String text) {
        System.out.println(Integer.parseInt(text));
    }
    public static void handleException(String text) {
        try {
            System.out.println(Integer.parseInt(text));
        } catch (NumberFormatException e) {
            System.out.println("Handled NumberFormatException.");
        } catch (RuntimeException e) {
            System.out.println("Handled RuntimeException.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter non-numeric text: ");
        String text = sc.next();
        // Uncomment to observe the unhandled exception:
        // generateException(text);
        handleException(text);
    }
}