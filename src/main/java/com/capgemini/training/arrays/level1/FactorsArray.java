package com.capgemini.training.arrays.level1;

import java.util.Scanner;

class FactorsArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            input.close();
            return;
        }

        int count = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];

        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        System.out.println("Factors of " + number + " are:");

        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + " ");
        }

        input.close();
    }
}
