package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

class FactorsBelowHundredWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        if (number > 0 && number < 100) {
            int counter = number - 1;

            System.out.println("Factors of " + number + " are:");

            while (counter > 1) {
                if (number % counter == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }

                counter--;
            }

            if (number > 1) {
                System.out.println(1);
            }
        } else {
            System.out.println("Please enter a positive integer below 100.");
        }

        input.close();
    }
}
