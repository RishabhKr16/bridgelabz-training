package com.capgemini.training.strings;
import java.util.Scanner;
public class CharacterFrequency {
    public static String[][] frequency(String text) {
        int[] freq = new int[256];
        boolean[] seen = new boolean[256];
        int count = 0;
        for (int i = 0; i < text.length(); i++) { freq[text.charAt(i)]++; if (!seen[text.charAt(i)]) { seen[text.charAt(i)] = true; count++; } }
        String[][] result = new String[count][2];
        int j = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (seen[ch]) { result[j++] = new String[]{String.valueOf(ch), String.valueOf(freq[ch])}; seen[ch] = false; }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String[][] data = frequency(sc.nextLine());
        System.out.println("Character\tFrequency");
        for (String[] row : data) System.out.println(row[0] + "\t\t" + row[1]);
    }
}