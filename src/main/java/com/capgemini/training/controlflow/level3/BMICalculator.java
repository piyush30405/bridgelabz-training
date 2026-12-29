package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = input.nextDouble();

        if (weight <= 0 || height <= 0) {
            System.out.println("Invalid weight or height.");
        } else {
            double heightInMeters = height / 100;
            double bmi = weight / (heightInMeters * heightInMeters);

            System.out.println("BMI = " + bmi);

            if (bmi < 18.5) {
                System.out.println("Weight Status: Underweight");
            } else if (bmi < 25) {
                System.out.println("Weight Status: Normal weight");
            } else if (bmi < 30) {
                System.out.println("Weight Status: Overweight");
            } else {
                System.out.println("Weight Status: Obese");
            }
        }

        input.close();
    }
}
