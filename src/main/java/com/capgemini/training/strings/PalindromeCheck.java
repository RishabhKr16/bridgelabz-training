package com.capgemini.training.strings;
import java.util.Scanner;
public class PalindromeCheck {
    public static boolean palindromeLoop(String text) {
        int start = 0, end = text.length() - 1;
        while (start < end) { if (text.charAt(start++) != text.charAt(end--)) return false; }
        return true;
    }
    public static boolean palindromeRecursive(String text, int start, int end) {
        if (start >= end) return true;
        if (text.charAt(start) != text.charAt(end)) return false;
        return palindromeRecursive(text, start + 1, end - 1);
    }
    public static char[] reverse(String text) {
        char[] result = new char[text.length()];
        for (int i = 0; i < text.length(); i++) result[i] = text.charAt(text.length() - 1 - i);
        return result;
    }
    public static boolean palindromeArray(String text) {
        char[] original = text.toCharArray(), rev = reverse(text);
        for (int i = 0; i < original.length; i++) if (original[i] != rev[i]) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.next();
        System.out.println("Loop: " + palindromeLoop(text));
        System.out.println("Recursion: " + palindromeRecursive(text, 0, text.length() - 1));
        System.out.println("Arrays: " + palindromeArray(text));
    }
}