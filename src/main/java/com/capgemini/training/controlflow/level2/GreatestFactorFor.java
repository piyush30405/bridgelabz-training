package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 1) {
            int greatestFactor = 1;

            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            System.out.println("Greatest factor of " + number
                    + " beside itself is " + greatestFactor);
        } else if (number == 1) {
            System.out.println("1 has no factor beside itself.");
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
