import java.util.Scanner;
class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int age = input.nextInt();

        boolean isEligible = age >= 18;

        System.out.println("Is the person eligible to vote? " + isEligible);

        input.close();
    }
}
