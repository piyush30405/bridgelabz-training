package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter height in centimeters: ");
        double height = input.nextDouble();

        double totalInches = height / 2.54;

        int feet = (int) (totalInches / 12);
        double inches = totalInches - (feet * 12);

        System.out.println("Your height in cm is " + height
                + ", while in feet is " + feet
                + " and inches is " + inches);

        input.close();
    }
}
