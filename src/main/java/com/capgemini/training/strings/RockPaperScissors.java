package com.capgemini.training.strings;
import java.util.Scanner;
public class RockPaperScissors {
    public static String computerChoice() {
        int n = (int)(Math.random() * 3);
        if (n == 0) return "Rock";
        if (n == 1) return "Paper";
        return "Scissors";
    }
    public static String winner(String user, String computer) {
        if (user.equals(computer)) return "Draw";
        if ((user.equals("Rock") && computer.equals("Scissors")) ||
            (user.equals("Paper") && computer.equals("Rock")) ||
            (user.equals("Scissors") && computer.equals("Paper"))) return "Player";
        return "Computer";
    }
    public static String[][] stats(int player, int computer, int draws, int games) {
        double p = games == 0 ? 0 : Math.round(player * 10000.0 / games) / 100.0;
        double c = games == 0 ? 0 : Math.round(computer * 10000.0 / games) / 100.0;
        return new String[][]{{"Player", String.valueOf(player), String.valueOf(p) + "%"},
                              {"Computer", String.valueOf(computer), String.valueOf(c) + "%"},
                              {"Draws", String.valueOf(draws), String.valueOf(games == 0 ? 0 : Math.round(draws * 10000.0 / games) / 100.0) + "%"}};
    }
    public static void display(String[][] data) {
        System.out.println("Side\tWins/Draws\tPercentage");
        for (String[] row : data) System.out.println(row[0] + "\t" + row[1] + "\t\t" + row[2]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of games: ");
        int games = sc.nextInt();
        int player = 0, computer = 0, draws = 0;
        for (int i = 0; i < games; i++) {
            System.out.print("Choose Rock, Paper, or Scissors: ");
            String user = sc.next();
            user = user.substring(0, 1).toUpperCase() + user.substring(1).toLowerCase();
            String comp = computerChoice(), result = winner(user, comp);
            System.out.println("Game " + (i + 1) + ": Player=" + user + ", Computer=" + comp + ", Result=" + result);
            if (result.equals("Player")) player++;
            else if (result.equals("Computer")) computer++;
            else draws++;
        }
        display(stats(player, computer, draws, games));
    }
}