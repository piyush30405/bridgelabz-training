package com.capgemini.training.methods.level3;

import java.util.Scanner;

class AdvancedNumberChecker {

    public static int[] findFactors(int number) {
        int count = 0;

        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }

        return factors;
    }

    public static int findGreatestFactor(int[] factors) {
        int greatest = 0;

        for (int factor : factors) {
            if (factor > greatest) {
                greatest = factor;
            }
        }

        return greatest;
    }

    public static int findSum(int[] factors) {
        int sum = 0;

        for (int factor : factors) {
            sum += factor;
        }

        return sum;
    }

    public static long findProduct(int[] factors) {
        long product = 1;

        for (int factor : factors) {
            product *= factor;
        }

        return product;
    }

    public static double findProductOfCubes(int[] factors) {
        double product = 1;

        for (int factor : factors) {
            product *= Math.pow(factor, 3);
        }

        return product;
    }

    public static boolean isPerfect(int number, int[] factors) {
        return findSum(factors) == number;
    }

    public static boolean isAbundant(int number, int[] factors) {
        return findSum(factors) > number;
    }

    public static boolean isDeficient(int number, int[] factors) {
        return findSum(factors) < number;
    }

    public static int factorial(int number) {
        int fact = 1;

        for (int i = 1; i <= number; i++) {
            fact *= i;
        }

        return fact;
    }

    public static boolean isStrong(int number) {
        int temp = number;
        int sum = 0;

        do {
            int digit = temp % 10;

            sum += factorial(digit);

            temp /= 10;
        } while (temp > 0);

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        int[] factors = findFactors(number);

        System.out.print("Proper Factors = ");

        for (int factor : factors) {
            System.out.print(factor + " ");
        }

        System.out.println();

        System.out.println("Greatest Proper Factor = "
                + findGreatestFactor(factors));

        System.out.println("Sum of Factors = " + findSum(factors));

        System.out.println("Product of Factors = "
                + findProduct(factors));

        System.out.println("Product of Cubes of Factors = "
                + findProductOfCubes(factors));

        System.out.println("Perfect Number = "
                + isPerfect(number, factors));

        System.out.println("Abundant Number = "
                + isAbundant(number, factors));

        System.out.println("Deficient Number = "
                + isDeficient(number, factors));

        System.out.println("Strong Number = " + isStrong(number));

        sc.close();
    }
}
