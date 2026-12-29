package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

class FactorsWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 0) {
            int counter = 1;

            System.out.println("Factors of " + number + " are:");

            while (counter <= number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
