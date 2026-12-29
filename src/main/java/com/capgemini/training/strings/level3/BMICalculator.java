package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class BMICalculator {

    public static double calculateBMI(double weight, double height) {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public static String getBMIStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static String[][] calculateResults(double[][] details) {
        String[][] results = new String[details.length][4];

        for (int i = 0; i < details.length; i++) {
            double weight = details[i][0];
            double height = details[i][1];

            double bmi = calculateBMI(weight, height);

            results[i][0] = String.valueOf(height);
            results[i][1] = String.valueOf(weight);
            results[i][2] = String.format("%.2f", bmi);
            results[i][3] = getBMIStatus(bmi);
        }

        return results;
    }

    public static void displayResults(String[][] results) {
        System.out.printf("%-10s %-12s %-12s %-12s %-15s%n",
                "Person", "Height(cm)", "Weight(kg)", "BMI", "Status");

        for (int i = 0; i < results.length; i++) {
            System.out.printf("%-10d %-12s %-12s %-12s %-15s%n",
                    i + 1,
                    results[i][0],
                    results[i][1],
                    results[i][2],
                    results[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] details = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            details[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            details[i][1] = sc.nextDouble();

            if (details[i][0] <= 0 || details[i][1] <= 0) {
                System.out.println("Invalid height or weight.");
                i--;
            }
        }

        String[][] results = calculateResults(details);

        displayResults(results);

        sc.close();
    }
}
