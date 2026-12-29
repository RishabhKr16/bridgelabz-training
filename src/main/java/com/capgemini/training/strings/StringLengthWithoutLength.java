package com.capgemini.training.strings;
import java.util.Scanner;
public class StringLengthWithoutLength {
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String text = sc.next();
        System.out.println("User length: " + findLength(text));
        System.out.println("Built-in length: " + text.length());
    }
}