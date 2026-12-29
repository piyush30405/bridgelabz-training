package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StudentScorecard {

    public static int[][] generateMarks(int numberOfStudents) {
        int[][] marks = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = 10 + (int) (Math.random() * 90);
            }
        }

        return marks;
    }

    public static double[][] calculateResults(int[][] marks) {
        double[][] results = new double[marks.length][4];

        for (int i = 0; i < marks.length; i++) {
            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            average = Math.round(average * 100.0) / 100.0;
            percentage = Math.round(percentage * 100.0) / 100.0;

            results[i][0] = total;
            results[i][1] = average;
            results[i][2] = percentage;
        }

        return results;
    }

    public static String getGrade(double percentage) {
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 80) {
            return "B";
        } else if (percentage >= 70) {
            return "C";
        } else if (percentage >= 60) {
            return "D";
        } else if (percentage >= 50) {
            return "E";
        } else {
            return "F";
        }
    }

    public static String[][] calculateGrades(double[][] results) {
        String[][] grades = new String[results.length][1];

        for (int i = 0; i < results.length; i++) {
            grades[i][0] = getGrade(results[i][2]);
        }

        return grades;
    }

    public static void displayScorecard(int[][] marks,
                                        double[][] results,
                                        String[][] grades) {
        System.out.printf(
                "%-8s %-10s %-10s %-10s %-10s %-10s %-12s %-8s%n",
                "Student", "Physics", "Chemistry", "Maths",
                "Total", "Average", "Percentage", "Grade");

        for (int i = 0; i < marks.length; i++) {
            System.out.printf(
                    "%-8d %-10d %-10d %-10d %-10.0f %-10.2f %-12.2f %-8s%n",
                    i + 1,
                    marks[i][0],
                    marks[i][1],
                    marks[i][2],
                    results[i][0],
                    results[i][1],
                    results[i][2],
                    grades[i][0]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Invalid number of students.");
            sc.close();
            return;
        }

        int[][] marks = generateMarks(numberOfStudents);

        double[][] results = calculateResults(marks);

        String[][] grades = calculateGrades(results);

        displayScorecard(marks, results, grades);

        sc.close();
    }
}
