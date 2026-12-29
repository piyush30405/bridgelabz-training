package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class VotingEligibility {

    public static int[] generateAges(int numberOfStudents) {
        int[] ages = new int[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            ages[i] = 10 + (int) (Math.random() * 90);
        }

        return ages;
    }

    public static String[][] checkEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] < 0) {
                result[i][1] = "Invalid Age";
            } else if (ages[i] >= 18) {
                result[i][1] = "Can Vote";
            } else {
                result[i][1] = "Cannot Vote";
            }
        }

        return result;
    }

    public static void displayResults(String[][] result) {
        System.out.printf("%-15s %-15s %-15s%n",
                "Student", "Age", "Eligibility");

        for (int i = 0; i < result.length; i++) {
            System.out.printf("%-15d %-15s %-15s%n",
                    i + 1, result[i][0], result[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numberOfStudents = 10;

        int[] ages = generateAges(numberOfStudents);

        String[][] result = checkEligibility(ages);

        displayResults(result);

        sc.close();
    }
}
