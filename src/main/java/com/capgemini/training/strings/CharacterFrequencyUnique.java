package com.capgemini.training.strings;
import java.util.Scanner;
public class CharacterFrequencyUnique {
    public static char[] uniqueCharacters(String text) {
        char[] temp = new char[text.length()];
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            boolean found = false;
            for (int j = 0; j < count; j++) if (temp[j] == text.charAt(i)) found = true;
            if (!found) temp[count++] = text.charAt(i);
        }
        char[] result = new char[count];
        for (int i = 0; i < count; i++) result[i] = temp[i];
        return result;
    }
    public static String[][] frequency(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) freq[text.charAt(i)]++;
        char[] unique = uniqueCharacters(text);
        String[][] result = new String[unique.length][2];
        for (int i = 0; i < unique.length; i++) result[i] = new String[]{String.valueOf(unique[i]), String.valueOf(freq[unique[i]])};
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