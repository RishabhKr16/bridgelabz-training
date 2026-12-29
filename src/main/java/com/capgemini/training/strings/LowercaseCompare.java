package com.capgemini.training.strings;
import java.util.Scanner;
public class LowercaseCompare {
    public static String toLower(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') ch = (char)(ch + 32);
            result += ch;
        }
        return result;
    }
    public static boolean compare(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++)
            if (a.charAt(i) != b.charAt(i)) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String user = toLower(text);
        String builtIn = text.toLowerCase();
        System.out.println("User lowercase: " + user);
        System.out.println("Built-in lowercase: " + builtIn);
        System.out.println("Same result: " + compare(user, builtIn));
    }
}