import java.util.Scanner;

class NaturalNumberSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        boolean isNaturalNumber = number > 0;
        int sum = number * (number + 1) / 2;

        System.out.println("Is the number natural? " + isNaturalNumber);

        if (isNaturalNumber) {
            System.out.println("Sum of " + number + " natural numbers: " + sum);
        }

        input.close();
    }
}