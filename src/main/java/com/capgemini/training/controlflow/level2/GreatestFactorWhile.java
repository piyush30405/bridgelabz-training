package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 1) {
            int greatestFactor = 1;
            int counter = number - 1;

            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                counter--;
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
