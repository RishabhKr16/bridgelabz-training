package com.capgemini.training.strings;
public class NullPointerExceptionDemo {
    public static void generateException() {
        String text = null;
        System.out.println(text.length());
    }
    public static void handleException() {
        String text = null;
        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Handled NullPointerException.");
        } catch (RuntimeException e) {
            System.out.println("Handled RuntimeException.");
        }
    }
    public static void main(String[] args) {
        // Uncomment to observe the unhandled exception:
        // generateException();
        handleException();
    }
}