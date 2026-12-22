package com.capgemini.training.programmingelement;
import java.util.Scanner;

public class FeeDiscountUserInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the fee: ");
        double fee = input.nextDouble();

        System.out.print("Enter the discount percentage: ");
        double discountPercentage = input.nextDouble();

        double discount = (fee * discountPercentage) / 100;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and the final fee is INR " + finalFee);

        input.close();
    }
}
