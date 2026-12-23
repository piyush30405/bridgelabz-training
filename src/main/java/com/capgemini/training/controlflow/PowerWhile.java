package com.capgemini.training.controlflow;

import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        if (number > 0 && power >= 0) {

            long result = 1;
            int counter = 0;

            while (counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println(number + " raised to the power " +
                    power + " is " + result);

        } else {
            System.out.println("Enter a positive base and non-negative power.");
        }

        input.close();
    }
}
