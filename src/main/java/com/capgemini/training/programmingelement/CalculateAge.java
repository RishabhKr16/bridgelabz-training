package com.capgemini.training.programmingelement;
public class CalculateAge {
    public static void main(String[] args) {

        // Declare and initialize variables
        String name = "Harry";
        int birthYear = 2000;
        int currentYear = 2024;

        // Calculate age
        int age = currentYear - birthYear;

        // Display the result
        System.out.println(name + "'s age in " + currentYear + " is " + age);
    }
}