package com.capgemini.training.strings;
import java.util.Scanner;
public class UniqueCharacters {
    public static int findLength(String text) {
        int n = 0;
        try { while (true) { text.charAt(n++); } }
        catch (StringIndexOutOfBoundsException e) { return n - 1; }
    }
    public static char[] uniqueCharacters(String text) {
        int n = findLength(text), count = 0;
        char[] temp = new char[n];
        for (int i = 0; i < n; i++) {
            boolean unique = true;
            for (int j = 0; j < i; j++) if (text.charAt(i) == text.charAt(j)) unique = false;
            if (unique) temp[count++] = text.charAt(i);
        }
        char[] result = new char[count];
        for (int i = 0; i < count; i++) result[i] = temp[i];
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        char[] result = uniqueCharacters(sc.nextLine());
        System.out.print("Unique characters: ");
        for (char ch : result) System.out.print(ch + " ");
    }
}