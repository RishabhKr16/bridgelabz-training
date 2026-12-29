package com.capgemini.training.strings;
import java.util.Scanner;
public class StringToCharArrayCompare {
    public static char[] getCharacters(String text) {
        char[] chars = new char[text.length()];
        for (int i = 0; i < text.length(); i++) chars[i] = text.charAt(i);
        return chars;
    }
    public static boolean compare(char[] a, char[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++)
            if (a[i] != b[i]) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.next();
        char[] user = getCharacters(text);
        char[] builtIn = text.toCharArray();
        System.out.println("Same arrays: " + compare(user, builtIn));
    }
}