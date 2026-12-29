package com.capgemini.training.strings;
import java.util.Scanner;
public class SubstringCompare {
    public static String makeSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) result += text.charAt(i);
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
        String text = sc.next();
        System.out.print("Start index: ");
        int start = sc.nextInt();
        System.out.print("End index: ");
        int end = sc.nextInt();
        String user = makeSubstring(text, start, end);
        String builtIn = text.substring(start, end);
        System.out.println("User substring: " + user);
        System.out.println("Built-in substring: " + builtIn);
        System.out.println("Same result: " + compare(user, builtIn));
    }
}