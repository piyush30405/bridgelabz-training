package com.capgemini.training.methods.level2;

import java.util.Scanner;

class RecursiveNaturalSum {

    public static int calculateSumRecursive(int number) {
        if (number == 0) {
            return 0;
        }

        return number + calculateSumRecursive(number - 1);
    }

    public static int calculateSumFormula(int number) {
        return number * (number + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Invalid natural number.");
        } else {
            int recursiveSum = calculateSumRecursive(number);
            int formulaSum = calculateSumFormula(number);

            System.out.println("Sum using recursion = " + recursiveSum);
            System.out.println("Sum using formula = " + formulaSum);

            if (recursiveSum == formulaSum) {
                System.out.println("Both results are equal.");
            } else {
                System.out.println("Both results are not equal.");
            }
        }

        sc.close();
    }
}
