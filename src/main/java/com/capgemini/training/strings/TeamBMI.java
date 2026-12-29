package com.capgemini.training.strings;
import java.util.Scanner;
public class TeamBMI {
    public static String[][] bmiStatus(double[][] people) {
        String[][] result = new String[people.length][4];
        for (int i = 0; i < people.length; i++) {
            double weight = people[i][0], height = people[i][1] / 100.0;
            double bmi = weight / (height * height);
            String status = bmi < 18.5 ? "Underweight" : bmi < 25 ? "Normal" : bmi < 30 ? "Overweight" : "Obese";
            result[i] = new String[]{String.valueOf(people[i][1]), String.valueOf(weight), String.format("%.2f", bmi), status};
        }
        return result;
    }
    public static String[][] getDetails(double[][] people) { return bmiStatus(people); }
    public static void display(String[][] data) {
        System.out.println("Height(cm)\tWeight(kg)\tBMI\tStatus");
        for (String[] row : data) System.out.println(row[0] + "\t\t" + row[1] + "\t\t" + row[2] + "\t" + row[3]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] people = new double[10][2];
        for (int i = 0; i < people.length; i++) {
            System.out.print("Person " + (i + 1) + " weight (kg): "); people[i][0] = sc.nextDouble();
            System.out.print("Person " + (i + 1) + " height (cm): "); people[i][1] = sc.nextDouble();
        }
        display(getDetails(people));
    }
}