package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class MatrixToOneDimensionalArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter rows and columns: ");
        int rows = input.nextInt();
        int columns = input.nextInt();

        // Validate dimensions before creating the matrix.
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid dimensions.");
            input.close();
            return;
        }

        int[][] matrix = new int[rows][columns];

        // Read matrix elements.
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Enter element: ");
                matrix[i][j] = input.nextInt();
            }
        }

        int[] array = new int[rows * columns];
        int index = 0;

        // Copy each matrix element into the one-dimensional array.
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                array[index++] = matrix[i][j];
            }
        }

        // Display the one-dimensional array.
        System.out.print("1D array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
        input.close();
    }
}