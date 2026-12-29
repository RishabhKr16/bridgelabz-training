
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double a;
        double b;
        double c;

        double operation1;
        double operation2;
        double operation3;
        double operation4;

        System.out.print("Enter value of a: ");
        a = input.nextDouble();

        System.out.print("Enter value of b: ");
        b = input.nextDouble();

        System.out.print("Enter value of c: ");
        c = input.nextDouble();

        operation1 = a + b * c;
        operation2 = a * b + c;
        operation3 = c + a / b;
        operation4 = a % b + c;

        System.out.println("The results of Double Operations are " +
                operation1 + ", " + operation2 + ", " +
                operation3 + ", and " + operation4);

        input.close();
    }
}
