
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a;
        int b;
        int c;

        int operation1;
        int operation2;
        int operation3;
        int operation4;

        System.out.print("Enter value of a: ");
        a = input.nextInt();

        System.out.print("Enter value of b: ");
        b = input.nextInt();

        System.out.print("Enter value of c: ");
        c = input.nextInt();

        operation1 = a + b * c;
        operation2 = a * b + c;
        operation3 = c + a / b;
        operation4 = a % b + c;

        System.out.println("The results of Int Operations are " +
                operation1 + ", " + operation2 + ", " +
                operation3 + ", and " + operation4);

        input.close();
    }
}
