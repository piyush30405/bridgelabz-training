package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class DeckOfCards {

    public static String[] initializeDeck() {
        String[] suits = {
            "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] ranks = {
            "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "Jack", "Queen", "King", "Ace"
        };

        String[] deck = new String[suits.length * ranks.length];

        int index = 0;

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[index] = ranks[j] + " of " + suits[i];
                index++;
            }
        }

        return deck;
    }

    public static String[] shuffleDeck(String[] deck) {
        for (int i = 0; i < deck.length; i++) {
            int randomCardNumber =
                    i + (int) (Math.random() * (deck.length - i));

            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }

        return deck;
    }

    public static String[][] distributeCards(
            String[] deck, int numberOfPlayers) {
        if (deck.length % numberOfPlayers != 0) {
            return null;
        }

        int cardsPerPlayer = deck.length / numberOfPlayers;

        String[][] players = new String[numberOfPlayers][cardsPerPlayer];

        int index = 0;

        for (int i = 0; i < numberOfPlayers; i++) {
            for (int j = 0; j < cardsPerPlayer; j++) {
                players[i][j] = deck[index++];
            }
        }

        return players;
    }

    public static void displayPlayers(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + " cards:");

            for (int j = 0; j < players[i].length; j++) {
                System.out.println(players[i][j]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int numberOfPlayers = sc.nextInt();

        if (numberOfPlayers <= 0 || numberOfPlayers > 52
                || 52 % numberOfPlayers != 0) {
            System.out.println(
                    "Invalid number of players. Choose a divisor of 52.");
            sc.close();
            return;
        }

        String[] deck = initializeDeck();

        System.out.println("Total cards in deck: " + deck.length);

        deck = shuffleDeck(deck);

        String[][] players = distributeCards(deck, numberOfPlayers);

        displayPlayers(players);

        sc.close();
    }
}
