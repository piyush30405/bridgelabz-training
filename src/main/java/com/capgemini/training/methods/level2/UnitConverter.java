package com.capgemini.training.methods.level2;

import java.util.Scanner;

class UnitConverter {

    public static double convertKmToMiles(double km) {
        return km * 0.621371;
    }

    public static double convertMilesToKm(double miles) {
        return miles * 1.60934;
    }

    public static double convertMetersToFeet(double meters) {
        return meters * 3.28084;
    }

    public static double convertFeetToMeters(double feet) {
        return feet * 0.3048;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter kilometers: ");
        double km = sc.nextDouble();

        System.out.print("Enter miles: ");
        double miles = sc.nextDouble();

        System.out.print("Enter meters: ");
        double meters = sc.nextDouble();

        System.out.print("Enter feet: ");
        double feet = sc.nextDouble();

        System.out.printf("Kilometers to Miles = %.4f%n",
                convertKmToMiles(km));

        System.out.printf("Miles to Kilometers = %.4f%n",
                convertMilesToKm(miles));

        System.out.printf("Meters to Feet = %.4f%n",
                convertMetersToFeet(meters));

        System.out.printf("Feet to Meters = %.4f%n",
                convertFeetToMeters(feet));

        sc.close();
    }
}
