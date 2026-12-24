package com.capgemini.training.practiceproblems;

import java.util.Scanner;

public class CylinderVolume {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius of cylinder: ");
        double radius = input.nextDouble();

        System.out.print("Enter height of cylinder: ");
        double height = input.nextDouble();

        double volume = Math.PI * radius * radius * height;

        System.out.println("The volume of the cylinder is " + volume);

        input.close();
    }
}
