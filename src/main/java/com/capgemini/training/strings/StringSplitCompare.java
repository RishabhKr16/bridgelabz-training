package com.capgemini.training.strings;
import java.util.Scanner;
public class StringSplitCompare {
    public static int findLength(String text) {
        int count = 0;
        try { while (true) { text.charAt(count++); } }
        catch (StringIndexOutOfBoundsException e) { return count - 1; }
    }
    public static String[] splitWords(String text) {
        int n = findLength(text), count = 0;
        boolean inWord = false;
        for (int i = 0; i < n; i++) {
            if (text.charAt(i) != ' ' && !inWord) { count++; inWord = true; }
            if (text.charAt(i) == ' ') inWord = false;
        }
        String[] words = new String[count];
        int j = 0, start = -1;
        for (int i = 0; i <= n; i++) {
            if (i < n && text.charAt(i) != ' ' && start == -1) start = i;
            if ((i == n || text.charAt(i) == ' ') && start != -1) {
                String word = "";
                for (int k = start; k < i; k++) word += text.charAt(k);
                words[j++] = word;
                start = -1;
            }
        }
        return words;
    }
    public static boolean compare(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) if (!a[i].equals(b[i])) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine().trim();
        String[] user = splitWords(text), builtIn = text.isEmpty() ? new String[0] : text.split("\\s+");
        System.out.println("Same result: " + compare(user, builtIn));
    }
}