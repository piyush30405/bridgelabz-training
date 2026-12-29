package com.capgemini.training.arrays.level1;

import java.util.Scanner;

class FootballTeamHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] heights = new double[11];

        double sum = 0.0;

        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();
            sum += heights[i];
        }

        double mean = sum / heights.length;

        System.out.println("Total height of the team = " + sum);
        System.out.println("Mean height of the team = " + mean);

        input.close();
    }
}
