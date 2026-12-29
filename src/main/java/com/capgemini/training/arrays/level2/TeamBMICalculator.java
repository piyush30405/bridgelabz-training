package com.capgemini.training.arrays.level2;

import java.util.Scanner;

class TeamBMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int numberOfPersons = input.nextInt();

        if (numberOfPersons <= 0) {
            System.out.println("Please enter a valid number of persons.");
            input.close();
            return;
        }

        double[] heights = new double[numberOfPersons];
        double[] weights = new double[numberOfPersons];
        double[] bmi = new double[numberOfPersons];
        String[] weightStatus = new String[numberOfPersons];

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nEnter details for Person " + (i + 1));

            System.out.print("Enter height in cm: ");
            heights[i] = input.nextDouble();

            while (heights[i] <= 0) {
                System.out.print("Invalid height. Enter again: ");
                heights[i] = input.nextDouble();
            }

            System.out.print("Enter weight in kg: ");
            weights[i] = input.nextDouble();

            while (weights[i] <= 0) {
                System.out.print("Invalid weight. Enter again: ");
                weights[i] = input.nextDouble();
            }

            double heightInMeters = heights[i] / 100;

            bmi[i] = weights[i] / (heightInMeters * heightInMeters);

            if (bmi[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] < 25) {
                weightStatus[i] = "Normal weight";
            } else if (bmi[i] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("\nBMI REPORT");

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Height = " + heights[i] + " cm");
            System.out.println("Weight = " + weights[i] + " kg");
            System.out.printf("BMI = %.2f%n", bmi[i]);
            System.out.println("Weight Status = " + weightStatus[i]);
        }

        input.close();
    }
}
