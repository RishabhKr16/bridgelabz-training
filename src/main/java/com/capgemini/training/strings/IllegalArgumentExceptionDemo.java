package com.capgemini.training.strings;
import java.util.Scanner;
public class IllegalArgumentExceptionDemo {
    public static void generateException(String text) {
        System.out.println(text.substring(4, 2));
    }
    public static void handleException(String text) {
        try {
            System.out.println(text.substring(4, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("Handled IllegalArgumentException.");
        } catch (RuntimeException e) {
            System.out.println("Handled RuntimeException.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text with at least 5 characters: ");
        String text = sc.next();
        // Uncomment to observe the unhandled exception:
        // generateException(text);
        handleException(text);
    }
}