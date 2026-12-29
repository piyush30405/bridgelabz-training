package com.capgemini.training.methods.level2;

import java.util.Scanner;

class DistanceUnitConverter {

    public static double convertYardsToFeet(double yards) {
        return yards * 3;
    }

    public static double convertFeetToYards(double feet) {
        return feet * 0.333333;
    }

    public static double convertMetersToInches(double meters) {
        return meters * 39.3701;
    }

    public static double convertInchesToMeters(double inches) {
        return inches * 0.0254;
    }

    public static double convertInchesToCm(double inches) {
        return inches * 2.54;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter yards: ");
        double yards = sc.nextDouble();

        System.out.print("Enter feet: ");
        double feet = sc.nextDouble();

        System.out.print("Enter meters: ");
        double meters = sc.nextDouble();

        System.out.print("Enter inches: ");
        double inches = sc.nextDouble();

        System.out.printf("Yards to Feet = %.4f%n",
                convertYardsToFeet(yards));

        System.out.printf("Feet to Yards = %.4f%n",
                convertFeetToYards(feet));

        System.out.printf("Meters to Inches = %.4f%n",
                convertMetersToInches(meters));

        System.out.printf("Inches to Meters = %.4f%n",
                convertInchesToMeters(inches));

        System.out.printf("Inches to Centimeters = %.4f%n",
                convertInchesToCm(inches));

        sc.close();
    }
}
