package com.capgemini.training.strings;
import java.util.Scanner;
public class ShortestLongestWords {
    public static int findLength(String text) {
        int count = 0;
        try { while (true) { text.charAt(count++); } }
        catch (StringIndexOutOfBoundsException e) { return count - 1; }
    }
    public static String[] splitWords(String text) {
        String cleaned = text.trim();
        if (cleaned.isEmpty()) return new String[0];
        int count = 1;
        for (int i = 0; i < findLength(cleaned); i++) if (cleaned.charAt(i) == ' ') count++;
        String[] words = new String[count];
        int j = 0, start = 0;
        for (int i = 0; i <= findLength(cleaned); i++) {
            if (i == findLength(cleaned) || cleaned.charAt(i) == ' ') {
                String word = "";
                for (int k = start; k < i; k++) word += cleaned.charAt(k);
                if (!word.isEmpty()) words[j++] = word;
                start = i + 1;
            }
        }
        if (j != words.length) {
            String[] compact = new String[j];
            for (int i = 0; i < j; i++) compact[i] = words[i];
            return compact;
        }
        return words;
    }
    public static String[][] wordsAndLengths(String[] words) {
        String[][] data = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            data[i][0] = words[i];
            data[i][1] = String.valueOf(findLength(words[i]));
        }
        return data;
    }
    public static int[] shortestLongest(String[][] data) {
        if (data.length == 0) return new int[]{-1, -1};
        int min = 0, max = 0;
        for (int i = 1; i < data.length; i++) {
            int len = Integer.parseInt(data[i][1]);
            if (len < Integer.parseInt(data[min][1])) min = i;
            if (len > Integer.parseInt(data[max][1])) max = i;
        }
        return new int[]{min, max};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String[][] data = wordsAndLengths(splitWords(text));
        int[] indexes = shortestLongest(data);
        if (indexes[0] == -1) System.out.println("No words entered.");
        else {
            System.out.println("Shortest: " + data[indexes[0]][0]);
            System.out.println("Longest: " + data[indexes[1]][0]);
        }
    }
}