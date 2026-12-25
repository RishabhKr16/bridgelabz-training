package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class StudentGradesMultidimensionalArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int number = input.nextInt();
        while (number <= 0) {
            System.out.print("Enter a positive count: ");
            number = input.nextInt();
        }

        int[][] marks = new int[number][3];
        double[] percentage = new double[number];
        String[] grade = new String[number];
        String[] subjects = {"Physics", "Chemistry", "Maths"};

        for (int i = 0; i < number; i++) {
            for (int j = 0; j < 3; j++) {
                do {
                    System.out.print("Enter " + subjects[j] + " marks for student " + (i + 1) + " (0-100): ");
                    marks[i][j] = input.nextInt();
                } while (marks[i][j] < 0 || marks[i][j] > 100);
            }
            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            grade[i] = "Use the grade guidelines supplied in instructions";
        }

        for (int i = 0; i < number; i++)
            System.out.printf("Student %d: Physics=%d, Chemistry=%d, Maths=%d, Percentage=%.2f%%, Grade=%s%n",
                    i + 1, marks[i][0], marks[i][1], marks[i][2], percentage[i], grade[i]);
        input.close();
    }
}