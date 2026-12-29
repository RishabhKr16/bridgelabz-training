package com.capgemini.training.strings;
import java.util.Scanner;
public class CharacterTypeTable {
    public static String charType(char ch) {
        if (ch >= 'A' && ch <= 'Z') ch = (char)(ch + 32);
        if (ch < 'a' || ch > 'z') return "Not a Letter";
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') return "Vowel";
        return "Consonant";
    }
    public static String[][] classify(String text) {
        String[][] data = new String[text.length()][2];
        for (int i = 0; i < text.length(); i++) {
            data[i][0] = String.valueOf(text.charAt(i));
            data[i][1] = charType(text.charAt(i));
        }
        return data;
    }
    public static void display(String[][] data) {
        System.out.println("Character\tType");
        for (String[] row : data) System.out.println(row[0] + "\t\t" + row[1]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        display(classify(sc.nextLine()));
    }
}