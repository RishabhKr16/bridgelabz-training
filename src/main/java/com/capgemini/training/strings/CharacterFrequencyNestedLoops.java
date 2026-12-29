package com.capgemini.training.strings;
import java.util.Scanner;
public class CharacterFrequencyNestedLoops {
    public static String[] frequency(String text) {
        char[] chars = text.toCharArray();
        int[] freq = new int[chars.length];
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0') continue;
            freq[i] = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) { freq[i]++; chars[j] = '0'; }
            }
        }
        String[] result = new String[chars.length];
        int count = 0;
        for (int i = 0; i < chars.length; i++) if (chars[i] != '0') result[count++] = chars[i] + " : " + freq[i];
        String[] compact = new String[count];
        for (int i = 0; i < count; i++) compact[i] = result[i];
        return compact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        for (String row : frequency(sc.nextLine())) System.out.println(row);
    }
}