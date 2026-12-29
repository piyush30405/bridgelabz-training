package com.capgemini.training.practiceproblems;

import java.util.Scanner;

class AreaOfCircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = input.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.println("Area of Circle = " + area);

        input.close();
    }
}
