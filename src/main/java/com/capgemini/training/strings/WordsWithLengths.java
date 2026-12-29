package com.capgemini.training.strings;
import java.util.Scanner;
public class WordsWithLengths {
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
                words[j++] = word; start = -1;
            }
        }
        return words;
    }
    public static String[][] wordsAndLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String[][] data = wordsAndLengths(splitWords(text));
        System.out.println("Word\tLength");
        for (String[] row : data) System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
    }
}