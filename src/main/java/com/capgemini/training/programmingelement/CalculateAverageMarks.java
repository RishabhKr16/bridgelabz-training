package com.capgemini.training.programmingelement;
public class CalculateAverageMarks {
    public static void main(String[] args) {

        // Store student details and marks
        String name = "Sam";
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalSubjects = 3;

        // Calculate total and average marks
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averageMarks = (double) totalMarks / totalSubjects;

        // Display the result
        System.out.println(name + "'s average mark in PCM is " + averageMarks + "%");
    }
}