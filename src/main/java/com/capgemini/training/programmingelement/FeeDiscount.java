package com.capgemini.training.programmingelement;
public class FeeDiscount {
    public static void main(String[] args) {
        // Declare variables
        double fee = 125000;
        double discountPercentage = 10;

        // Calculate discount and final fee
        double discount = (fee * discountPercentage) / 100;
        double finalFee = fee - discount;

        // Display the results
        System.out.println("The discount amount is INR " + discount
                + " and the final fee is INR " + finalFee);
    }
}