package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in centimeters: ");
        double base = input.nextDouble();

        System.out.print("Enter height in centimeters: ");
        double height = input.nextDouble();

        double areaCm = 0.5 * base * height;
        double areaInches = areaCm / (2.54 * 2.54);

        System.out.println("Area in square centimeters = " + areaCm);
        System.out.println("Area in square inches = " + areaInches);

        input.close();
    }
}
