package com.capgemini.training.methods.level3;

import java.util.Random;

class FootballTeamHeight {

    public static int[] generateHeights() {
        int[] heights = new int[11];
        Random random = new Random();

        for (int i = 0; i < heights.length; i++) {
            heights[i] = random.nextInt(101) + 150;
        }

        return heights;
    }

    public static int calculateSum(int[] heights) {
        int sum = 0;

        for (int height : heights) {
            sum += height;
        }

        return sum;
    }

    public static double calculateMean(int[] heights) {
        return (double) calculateSum(heights) / heights.length;
    }

    public static int findShortest(int[] heights) {
        int shortest = heights[0];

        for (int height : heights) {
            if (height < shortest) {
                shortest = height;
            }
        }

        return shortest;
    }

    public static int findTallest(int[] heights) {
        int tallest = heights[0];

        for (int height : heights) {
            if (height > tallest) {
                tallest = height;
            }
        }

        return tallest;
    }

    public static void main(String[] args) {
        int[] heights = generateHeights();

        System.out.println("Football Team Heights:");

        for (int i = 0; i < heights.length; i++) {
            System.out.println("Player " + (i + 1) + ": " + heights[i] + " cm");
        }

        System.out.println("\nTotal Height = " + calculateSum(heights));
        System.out.printf("Mean Height = %.2f cm%n", calculateMean(heights));
        System.out.println("Shortest Height = " + findShortest(heights) + " cm");
        System.out.println("Tallest Height = " + findTallest(heights) + " cm");
    }
}
