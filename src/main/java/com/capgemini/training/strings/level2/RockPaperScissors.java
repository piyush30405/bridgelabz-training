package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class RockPaperScissors {

    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    public static String findWinner(String player, String computer) {
        if (player.equals(computer)) {
            return "Draw";
        }

        if (player.equals("Rock") && computer.equals("Scissors")
                || player.equals("Paper") && computer.equals("Rock")
                || player.equals("Scissors") && computer.equals("Paper")) {
            return "Player";
        }

        return "Computer";
    }

    public static String[][] calculateResults(int playerWins,
                                               int computerWins,
                                               int draws,
                                               int totalGames) {
        double playerPercentage =
                (playerWins * 100.0) / totalGames;

        double computerPercentage =
                (computerWins * 100.0) / totalGames;

        return new String[][]{
            {"Player Wins", String.valueOf(playerWins)},
            {"Computer Wins", String.valueOf(computerWins)},
            {"Draws", String.valueOf(draws)},
            {"Player Win Percentage",
                    String.format("%.2f%%", playerPercentage)},
            {"Computer Win Percentage",
                    String.format("%.2f%%", computerPercentage)}
        };
    }

    public static void displayResults(String[][] results) {
        System.out.println("\nFinal Results");

        System.out.printf("%-25s %-15s%n", "Category", "Value");

        for (int i = 0; i < results.length; i++) {
            System.out.printf("%-25s %-15s%n",
                    results[i][0], results[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int totalGames = sc.nextInt();

        if (totalGames <= 0) {
            System.out.println("Number of games must be positive.");
            sc.close();
            return;
        }

        int playerWins = 0;
        int computerWins = 0;
        int draws = 0;

        for (int i = 1; i <= totalGames; i++) {
            System.out.println("\nGame " + i);
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice. Try again.");
                i--;
                continue;
            }

            String playerChoice;

            if (choice == 1) {
                playerChoice = "Rock";
            } else if (choice == 2) {
                playerChoice = "Paper";
            } else {
                playerChoice = "Scissors";
            }

            String computerChoice = getComputerChoice();

            String winner = findWinner(playerChoice, computerChoice);

            System.out.println("Player: " + playerChoice);
            System.out.println("Computer: " + computerChoice);

            if (winner.equals("Player")) {
                System.out.println("Player wins!");
                playerWins++;
            } else if (winner.equals("Computer")) {
                System.out.println("Computer wins!");
                computerWins++;
            } else {
                System.out.println("Match Draw!");
                draws++;
            }
        }

        String[][] results = calculateResults(
                playerWins, computerWins, draws, totalGames);

        displayResults(results);

        sc.close();
    }
}
