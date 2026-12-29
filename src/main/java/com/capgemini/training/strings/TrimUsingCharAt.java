package com.capgemini.training.strings;
import java.util.Scanner;
public class TrimUsingCharAt {
    public static int[] trimBounds(String text) {
        int start = 0, end = text.length() - 1;
        while (start <= end && text.charAt(start) == ' ') start++;
        while (end >= start && text.charAt(end) == ' ') end--;
        return new int[]{start, end + 1};
    }
    public static String makeSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) result += text.charAt(i);
        return result;
    }
    public static boolean compare(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) if (a.charAt(i) != b.charAt(i)) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text with spaces: ");
        String text = sc.nextLine();
        int[] bounds = trimBounds(text);
        String user = makeSubstring(text, bounds[0], bounds[1]);
        String builtIn = text.trim();
        System.out.println("Trimmed: [" + user + "]");
        System.out.println("Same result: " + compare(user, builtIn));
    }
}