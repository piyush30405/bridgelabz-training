package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

class FactorsBelowHundredFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        if (number > 0 && number < 100) {
            System.out.println("Factors of " + number + " are:");

            for (int i = 100; i >= 1; i--) {
                if (i < number && number % i == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        } else {
            System.out.println("Please enter a positive integer below 100.");
        }

        input.close();
    }
}
