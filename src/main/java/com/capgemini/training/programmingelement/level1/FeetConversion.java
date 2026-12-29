package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

class FeetConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double distanceInYards = distanceInFeet / 3;
        double distanceInMiles = distanceInYards / 1760;

        System.out.println("Distance in yards = " + distanceInYards);
        System.out.println("Distance in miles = " + distanceInMiles);

        input.close();
    }
}
