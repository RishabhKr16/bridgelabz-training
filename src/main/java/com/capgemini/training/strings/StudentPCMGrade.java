package com.capgemini.training.strings;
import java.util.Scanner;
public class StudentPCMGrade {
    public static int[][] generateScores(int students) {
        int[][] scores = new int[students][3];
        for (int i = 0; i < students; i++)
            for (int j = 0; j < 3; j++) scores[i][j] = 10 + (int)(Math.random() * 91);
        return scores;
    }
    public static double[][] calculate(int[][] scores) {
        double[][] data = new double[scores.length][4];
        for (int i = 0; i < scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double avg = total / 3.0, percent = total / 3.0;
            data[i][0] = total;
            data[i][1] = Math.round(avg * 100.0) / 100.0;
            data[i][2] = Math.round(percent * 100.0) / 100.0;
            data[i][3] = total;
        }
        return data;
    }
    public static String[][] grades(double[][] values) {
        String[][] result = new String[values.length][1];
        for (int i = 0; i < values.length; i++) {
            double p = values[i][2];
            // Adjust these thresholds to match the training reference table.
            if (p >= 90) result[i][0] = "A";
            else if (p >= 80) result[i][0] = "B";
            else if (p >= 70) result[i][0] = "C";
            else if (p >= 60) result[i][0] = "D";
            else if (p >= 40) result[i][0] = "E";
            else result[i][0] = "F";
        }
        return result;
    }
    public static void display(int[][] scores, double[][] values, String[][] grade) {
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercent\tGrade");
        for (int i = 0; i < scores.length; i++)
            System.out.println((i+1) + "\t" + scores[i][0] + "\t" + scores[i][1] + "\t\t" + scores[i][2] +
                "\t" + (int)values[i][0] + "\t" + values[i][1] + "\t" + values[i][2] + "%\t" + grade[i][0]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = sc.nextInt();
        int[][] scores = generateScores(n);
        double[][] values = calculate(scores);
        display(scores, values, grades(values));
    }
}