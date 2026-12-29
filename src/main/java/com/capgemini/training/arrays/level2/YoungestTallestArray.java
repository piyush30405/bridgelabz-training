package com.capgemini.training.arrays.level2;

import java.util.Scanner;

class YoungestTallestArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};

        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = input.nextInt();

            while (ages[i] <= 0) {
                System.out.print("Enter a valid age: ");
                ages[i] = input.nextInt();
            }

            System.out.print("Enter height of " + names[i] + ": ");
            heights[i] = input.nextDouble();

            while (heights[i] <= 0) {
                System.out.print("Enter a valid height: ");
                heights[i] = input.nextDouble();
            }
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest friend is " + names[youngestIndex]
                + " with age " + ages[youngestIndex]);

        System.out.println("Tallest friend is " + names[tallestIndex]
                + " with height " + heights[tallestIndex]);

        input.close();
    }
}
