package com.capgemini.training.methods;

import java.util.Scanner;

public class NumberSign {
    public int checkNumberSign(int number) {
        int result;

        if (number < 0) {
            result = -1;
        } else if (number > 0) {
            result = 1;
        } else {
            result = 0;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NumberSign calculator = new NumberSign();

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int result = calculator.checkNumberSign(number);

        if (result == -1) {
            System.out.println("Negative Number");
        } else if (result == 1) {
            System.out.println("Positive Number");
        } else {
            System.out.println("Zero");
        }

        input.close();
    }
}
