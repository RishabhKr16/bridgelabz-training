
import java.util.Scanner;

class DivisibilityChecker {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        int number = input.nextInt();

        // Check whether the number is divisible by 5
        boolean isDivisibleByFive = number % 5 == 0;

        // Print the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisibleByFive);

        // Close the Scanner
        input.close();
    }
}
