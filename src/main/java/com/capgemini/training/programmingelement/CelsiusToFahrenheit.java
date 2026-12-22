
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius;
        double fahrenheitResult;
        double conversionFactor;
        double offset;

        conversionFactor = 9.0 / 5.0;
        offset = 32.0;

        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        fahrenheitResult = (celsius * conversionFactor) + offset;

        System.out.println("The " + celsius + " Celsius is " +
                fahrenheitResult + " Fahrenheit");

        input.close();
    }
}
