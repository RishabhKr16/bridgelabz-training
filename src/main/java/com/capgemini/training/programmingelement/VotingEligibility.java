package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] ages = new int[10];

        // Read and validate the ages of ten students.
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();

            if (ages[i] < 0) {
                System.out.println("Invalid age.");
                input.close();
                return;
            }
        }

        // Check voting eligibility for each student.
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] >= 18) {
                System.out.println("The student with age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with age " + ages[i] + " cannot vote.");
            }
        }
        input.close();
    }
}