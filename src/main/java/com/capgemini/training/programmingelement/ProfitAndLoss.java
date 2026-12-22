package com.capgemini.training.programmingelement;
public class ProfitAndLoss {
    public static void main(String[] args) {
        // Declare variables
        double costPrice = 129;
        double sellingPrice = 191;

        // Calculate profit and percentage
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        // Display results in a single print statement
        System.out.println("The Cost Price is INR " + costPrice
                + ", Selling Price is INR " + sellingPrice
                + ", Profit is INR " + profit
                + " and the Profit Percentage is " + profitPercentage + "%");
    }
}