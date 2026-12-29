import java.util.Scanner;

public class StudentScorecard {
    static int[][] generateScores(int count) {
        int[][] scores = new int[count][3];
        for (int i=0; i<count; i++) for (int j=0; j<3; j++) scores[i][j] = 10 + (int)(Math.random()*90);
        return scores;
    }
    static double[][] calculate(int[][] scores) {
        double[][] result = new double[scores.length][3];
        for (int i=0; i<scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            result[i][0] = total;
            result[i][1] = Math.round((total / 3.0) * 100.0) / 100.0;
            result[i][2] = Math.round((total / 300.0 * 100.0) * 100.0) / 100.0;
        }
        return result;
    }
    static void display(int[][] scores, double[][] result) {
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");
        for (int i=0; i<scores.length; i++)
            System.out.printf("%d\t%d\t%d\t\t%d\t%.0f\t%.2f\t%.2f%%%n", i+1, scores[i][0], scores[i][1], scores[i][2], result[i][0], result[i][1], result[i][2]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = sc.nextInt();
        if (n > 0) { int[][] scores = generateScores(n); display(scores, calculate(scores)); }
        else System.out.println("Enter a positive number.");
        sc.close();
    }
}