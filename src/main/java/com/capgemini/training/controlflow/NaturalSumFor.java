package com.capgemini.training.controlflow;
import java.util.Scanner;

public class NaturalSumFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 0) {

            // Calculate sum using formula
            int formulaSum = number * (number + 1) / 2;

            // Calculate sum using for loop
            int loopSum = 0;

            for (int i = 1; i <= number; i++) {
                loopSum = loopSum + i;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);

            if (formulaSum == loopSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are different.");
            }

        } else {
            System.out.println("The number " + number +
                    " is not a natural number.");
        }

        input.close();
    }
}