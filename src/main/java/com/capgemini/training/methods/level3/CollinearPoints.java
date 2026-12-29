package com.capgemini.training.methods.level3;

import java.util.Scanner;

class CollinearPoints {

    public static boolean checkCollinearUsingSlope(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {
        double slopeAB = (y2 - y1) * (x3 - x2);

        double slopeBC = (y3 - y2) * (x2 - x1);

        return Math.abs(slopeAB - slopeBC) < 1e-10;
    }

    public static double calculateTriangleArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {
        double area = 0.5 * Math.abs(
                x1 * (y2 - y3)
                + x2 * (y3 - y1)
                + x3 * (y1 - y2)
        );

        return area;
    }

    public static boolean checkCollinearUsingArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {
        return calculateTriangleArea(
                x1, y1, x2, y2, x3, y3) < 1e-10;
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

        System.out.print("Enter x3: ");
        double x3 = sc.nextDouble();

        System.out.print("Enter y3: ");
        double y3 = sc.nextDouble();

        boolean slopeResult = checkCollinearUsingSlope(
                x1, y1, x2, y2, x3, y3);

        double area = calculateTriangleArea(
                x1, y1, x2, y2, x3, y3);

        boolean areaResult = checkCollinearUsingArea(
                x1, y1, x2, y2, x3, y3);

        System.out.println("\nUsing Slope Formula:");

        if (slopeResult) {
            System.out.println("The three points are collinear.");
        } else {
            System.out.println("The three points are not collinear.");
        }

        System.out.println("\nUsing Triangle Area Formula:");

        System.out.println("Triangle Area = " + area);

        if (areaResult) {
            System.out.println("The three points are collinear.");
        } else {
            System.out.println("The three points are not collinear.");
        }

        sc.close();
    }
}
