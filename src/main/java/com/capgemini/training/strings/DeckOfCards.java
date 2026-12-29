package com.capgemini.training.strings;
import java.util.Scanner;
public class DeckOfCards {
    static String[] suits = {"Hearts","Diamonds","Clubs","Spades"};
    static String[] ranks = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
    public static String[] initializeDeck() {
        String[] deck = new String[suits.length * ranks.length];
        int k = 0;
        for (String suit : suits) for (String rank : ranks) deck[k++] = rank + " of " + suit;
        return deck;
    }
    public static String[] shuffle(String[] deck) {
        for (int i = 0; i < deck.length; i++) {
            int r = i + (int)(Math.random() * (deck.length - i));
            String temp = deck[i]; deck[i] = deck[r]; deck[r] = temp;
        }
        return deck;
    }
    public static String[][] distribute(String[] deck, int players, int cardsPerPlayer) {
        if (players <= 0 || cardsPerPlayer <= 0 || players * cardsPerPlayer > deck.length) return new String[0][0];
        String[][] result = new String[players][cardsPerPlayer];
        for (int i = 0; i < players; i++) for (int j = 0; j < cardsPerPlayer; j++) result[i][j] = deck[i * cardsPerPlayer + j];
        return result;
    }
    public static void display(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("Player " + (i + 1) + ":");
            for (String card : players[i]) System.out.println("  " + card);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of players: "); int n = sc.nextInt();
        System.out.print("Cards per player: "); int c = sc.nextInt();
        String[] deck = shuffle(initializeDeck());
        String[][] hands = distribute(deck, n, c);
        if (hands.length == 0) System.out.println("Invalid distribution.");
        else display(hands);
    }
}