package com.capgemini.training.strings;
import java.util.Scanner;
public class StudentVotingEligibility {
    public static int[] getAges(int a1, int a2, int a3, int a4, int a5, int a6, int a7, int a8, int a9, int a10) {
        return new int[]{a1,a2,a3,a4,a5,a6,a7,a8,a9,a10};
    }
    public static String[][] eligibility(int[] ages) {
        String[][] data = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            data[i][0] = String.valueOf(ages[i]);
            data[i][1] = String.valueOf(ages[i] >= 18);
        }
        return data;
    }
    public static void display(String[][] data) {
        System.out.println("Age\tCan Vote");
        for (String[] row : data) System.out.println(row[0] + "\t" + row[1]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ages = new int[10];
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();
        }
        display(eligibility(ages));
    }
}