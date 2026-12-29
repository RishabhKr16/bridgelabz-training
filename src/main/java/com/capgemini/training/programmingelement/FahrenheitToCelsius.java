
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double fahrenheit;
        double celsiusResult;
        double offset;
        double conversionFactor;

        offset = 32.0;
        conversionFactor = 5.0 / 9.0;

        System.out.print("Enter temperature in Fahrenheit: ");
        fahrenheit = input.nextDouble();

        celsiusResult = (fahrenheit - offset) * conversionFactor;

        System.out.println("The " + fahrenheit + " Fahrenheit is " +
                celsiusResult + " Celsius");

        input.close();
    }
}
