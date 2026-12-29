package com.capgemini.training.methods;

import java.util.Scanner;

public class MaximumHandshakes {
    public int calculateHandshakes(int numberOfStudents) {
        int handshakes = numberOfStudents * (numberOfStudents - 1) / 2;
        return handshakes;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MaximumHandshakes calculator = new MaximumHandshakes();

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int handshakes = calculator.calculateHandshakes(numberOfStudents);

        System.out.println("Maximum Handshakes: " + handshakes);

        input.close();
    }
}
