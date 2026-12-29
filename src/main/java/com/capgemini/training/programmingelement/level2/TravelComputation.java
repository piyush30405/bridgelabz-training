package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

class TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter intermediate city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " in miles: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " in miles: ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter hours for first journey: ");
        int hours1 = input.nextInt();

        System.out.print("Enter minutes for first journey: ");
        int minutes1 = input.nextInt();

        System.out.print("Enter hours for second journey: ");
        int hours2 = input.nextInt();

        System.out.print("Enter minutes for second journey: ");
        int minutes2 = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        int totalTime = (hours1 * 60 + minutes1)
                + (hours2 * 60 + minutes2);

        int totalHours = totalTime / 60;
        int remainingMinutes = totalTime % 60;

        System.out.println("Total distance travelled by " + name
                + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance + " miles");

        System.out.println("Total travel time is "
                + totalHours + " hours and "
                + remainingMinutes + " minutes");

        input.close();
    }
}
