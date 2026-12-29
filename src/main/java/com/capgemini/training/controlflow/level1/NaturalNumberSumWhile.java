package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

class NaturalNumberSumWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 0) {
            long formulaSum = (long) number * (number + 1) / 2;

            long loopSum = 0;
            int counter = 1;

            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Sum using while loop = " + loopSum);

            if (formulaSum == loopSum) {
                System.out.println("Both results are correct and equal.");
            } else {
                System.out.println("The results are not equal.");
            }
        } else {
            System.out.println("The number is not a natural number.");
        }

        input.close();
    }
}
