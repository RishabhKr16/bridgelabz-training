package com.capgemini.training.methods;

public class SpringSeason {
    public boolean isSpringSeason(int month, int day) {
        boolean isSpring = (month == 3 && day >= 20)
                || (month > 3 && month < 6)
                || (month == 6 && day <= 20);

        return isSpring;
    }

    public static void main(String[] args) {
        SpringSeason calculator = new SpringSeason();

        if (args.length != 2) {
            System.out.println("Provide month and day as command-line arguments.");
            return;
        }

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        boolean isSpring = calculator.isSpringSeason(month, day);

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
