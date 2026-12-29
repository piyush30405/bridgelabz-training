package com.capgemini.training.methods.level3;

import java.util.Scanner;

class EuclideanDistance {

    public static double calculateDistance(
            double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;

        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }

    public static double[] calculateLineEquation(
            double x1, double y1, double x2, double y2) {
        if (x1 == x2) {
            return null;
        }

        double slope = (y2 - y1) / (x2 - x1);

        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = calculateDistance(x1, y1, x2, y2);

        System.out.printf("Euclidean Distance = %.2f%n", distance);

        if (x1 == x2) {
            System.out.println("The line is vertical.");
            System.out.println("Equation: x = " + x1);
        } else {
            double[] equation = calculateLineEquation(x1, y1, x2, y2);

            double slope = equation[0];
            double intercept = equation[1];

            System.out.printf("Slope = %.2f%n", slope);

            System.out.printf("Y-Intercept = %.2f%n", intercept);

            System.out.printf("Equation: y = %.2fx + %.2f%n",
                    slope, intercept);
        }

        sc.close();
    }
}
