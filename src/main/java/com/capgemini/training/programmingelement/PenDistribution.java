package com.capgemini.training.programmingelement;
public class PenDistribution {
    public static void main(String[] args) {
        // Declare variables
        int totalPens = 14;
        int numberOfStudents = 3;

        // Calculate distribution
        int pensPerStudent = totalPens / numberOfStudents;
        int remainingPens = totalPens % numberOfStudents;

        // Display the results
        System.out.println("The Pen Per Student is " + pensPerStudent
                + " and the remaining pen is " + remainingPens);
    }
}