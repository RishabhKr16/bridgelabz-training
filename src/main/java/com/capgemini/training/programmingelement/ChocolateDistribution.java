
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numberOfChocolates;
        int numberOfChildren;
        int chocolatesPerChild;
        int remainingChocolates;

        System.out.print("Enter number of chocolates: ");
        numberOfChocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        numberOfChildren = input.nextInt();

        chocolatesPerChild = numberOfChocolates / numberOfChildren;
        remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.println("The number of chocolates each child gets is " +
                chocolatesPerChild + " and the number of remaining chocolates are " +
                remainingChocolates);

        input.close();
    }
}
