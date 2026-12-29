package com.capgemini.training.methods.level1;

import java.util.Scanner;

class WindChill {

    public static double calculateWindChill(double temperature, double windSpeed) {
        double windChill = 35.74
                + (0.6215 * temperature)
                + ((0.4275 * temperature - 35.75)
                * Math.pow(windSpeed, 0.16));

        return windChill;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double temperature = sc.nextDouble();

        System.out.print("Enter wind speed in miles per hour: ");
        double windSpeed = sc.nextDouble();

        if (windSpeed < 0) {
            System.out.println("Wind speed cannot be negative.");
        } else if (windSpeed == 0) {
            System.out.println("Wind speed must be greater than zero.");
        } else {
            double result = calculateWindChill(temperature, windSpeed);

            System.out.printf("Wind Chill Temperature = %.2f%n", result);
        }

        sc.close();
    }
}
