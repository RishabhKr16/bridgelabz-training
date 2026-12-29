package com.capgemini.training.methods;

import java.util.Scanner;
import java.util.Arrays;

public class Quadratic {
    public double[] findRoots(double a, double b, double c) {
        if (a == 0) {
            return new double[0];
        }

        double delta = Math.pow(b, 2) - 4 * a * c;

        if (delta > 0) {
            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);

            return new double[]{root1, root2};
        } else if (delta == 0) {
            double root = -b / (2 * a);

            return new double[]{root};
        }

        return new double[0];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Quadratic calculator = new Quadratic();

        System.out.print("Enter coefficient a: ");
        double a = input.nextDouble();

        System.out.print("Enter coefficient b: ");
        double b = input.nextDouble();

        System.out.print("Enter coefficient c: ");
        double c = input.nextDouble();

        double[] roots = calculator.findRoots(a, b, c);

        if (roots.length == 0) {
            System.out.println("No real roots or invalid quadratic equation.");
        } else {
            System.out.println("Roots: " + Arrays.toString(roots));
        }

        input.close();
    }
}
