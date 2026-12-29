package com.capgemini.training.methods.level2;

import java.util.Scanner;

class TeamBMICalculation {

    public static void calculateBMI(double[][] persons) {
        for (int i = 0; i < persons.length; i++) {
            double weight = persons[i][0];
            double height = persons[i][1] / 100;

            persons[i][2] = weight / (height * height);
        }
    }

    public static String[] determineBMIStatus(double[][] persons) {
        String[] status = new String[persons.length];

        for (int i = 0; i < persons.length; i++) {
            double bmi = persons[i][2];

            if (bmi < 18.5) {
                status[i] = "Underweight";
            } else if (bmi < 25) {
                status[i] = "Normal weight";
            } else if (bmi < 30) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] persons = new double[10][3];

        for (int i = 0; i < persons.length; i++) {
            System.out.println("\nEnter details for Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            persons[i][0] = sc.nextDouble();

            while (persons[i][0] <= 0) {
                System.out.print("Enter a valid weight: ");
                persons[i][0] = sc.nextDouble();
            }

            System.out.print("Enter height in cm: ");
            persons[i][1] = sc.nextDouble();

            while (persons[i][1] <= 0) {
                System.out.print("Enter a valid height: ");
                persons[i][1] = sc.nextDouble();
            }
        }

        calculateBMI(persons);

        String[] status = determineBMIStatus(persons);

        System.out.println("\nBMI REPORT");

        for (int i = 0; i < persons.length; i++) {
            System.out.println("\nPerson " + (i + 1));

            System.out.println("Weight = " + persons[i][0] + " kg");

            System.out.println("Height = " + persons[i][1] + " cm");

            System.out.printf("BMI = %.2f%n", persons[i][2]);

            System.out.println("BMI Status = " + status[i]);
        }

        sc.close();
    }
}
