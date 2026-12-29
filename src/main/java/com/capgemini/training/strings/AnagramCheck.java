package com.capgemini.training.strings;
import java.util.Scanner;
public class AnagramCheck {
    public static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) return false;
        int[] freq = new int[256];
        for (int i = 0; i < a.length(); i++) { freq[a.charAt(i)]++; freq[b.charAt(i)]--; }
        for (int n : freq) if (n != 0) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first text: "); String a = sc.next();
        System.out.print("Enter second text: "); String b = sc.next();
        System.out.println("Anagrams: " + areAnagrams(a, b));
    }
}