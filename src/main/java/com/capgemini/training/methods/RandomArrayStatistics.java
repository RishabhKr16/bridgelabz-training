package com.capgemini.training.methods;

import java.util.Scanner;
import java.util.Arrays;

public class RandomArrayStatistics {
    public int[] generate4DigitRandomArray(int size) {
        int minimum = 1000;
        int range = 9000;
        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * range) + minimum;
        }

        return numbers;
    }

    public double[] findAverageMinMax(int[] numbers) {
        double sum = 0;
        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
            minimum = Math.min(minimum, numbers[i]);
            maximum = Math.max(maximum, numbers[i]);
        }

        double average = sum / numbers.length;

        return new double[]{average, minimum, maximum};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RandomArrayStatistics calculator = new RandomArrayStatistics();

        System.out.print("Enter array size: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Size must be positive.");
        } else {
            int[] numbers = calculator.generate4DigitRandomArray(size);
            double[] statistics = calculator.findAverageMinMax(numbers);

            System.out.println("Random Numbers: " + Arrays.toString(numbers));
            System.out.println("Average: " + statistics[0]);
            System.out.println("Minimum: " + statistics[1]);
            System.out.println("Maximum: " + statistics[2]);
        }

        input.close();
    }
}
