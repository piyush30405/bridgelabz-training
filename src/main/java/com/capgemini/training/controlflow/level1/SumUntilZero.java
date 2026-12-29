package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

class SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        System.out.println("Enter numbers (0 to stop):");

        double number = input.nextDouble();

        while (number != 0) {
            total += number;

            System.out.print("Enter another number: ");
            number = input.nextDouble();
        }

        System.out.println("Total sum = " + total);

        input.close();
    }
}
