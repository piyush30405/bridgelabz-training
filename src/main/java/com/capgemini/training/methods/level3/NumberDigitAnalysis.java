package com.capgemini.training.methods.level3;

import java.util.Scanner;

class NumberDigitAnalysis {

    public static int countDigits(int number) {
        int count = 0;

        do {
            count++;
            number /= 10;
        } while (number > 0);

        return count;
    }

    public static int[] storeDigits(int number) {
        int[] digits = new int[countDigits(number)];

        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    public static int findSum(int[] digits) {
        int sum = 0;

        for (int digit : digits) {
            sum += digit;
        }

        return sum;
    }

    public static double findSumOfSquares(int[] digits) {
        double sum = 0;

        for (int digit : digits) {
            sum += Math.pow(digit, 2);
        }

        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {
        int sum = findSum(digits);

        return sum != 0 && number % sum == 0;
    }

    public static int[][] findDigitFrequency(int[] digits) {
        int[][] frequency = new int[10][2];

        for (int i = 0; i < 10; i++) {
            frequency[i][0] = i;
            frequency[i][1] = 0;
        }

        for (int digit : digits) {
            frequency[digit][1]++;
        }

        return frequency;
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

        int[] digits = storeDigits(number);

        System.out.println("Number of Digits = " + digits.length);

        System.out.println("Sum of Digits = " + findSum(digits));

        System.out.println("Sum of Squares = " + findSumOfSquares(digits));

        System.out.println("Harshad Number = "
                + isHarshadNumber(number, digits));

        int[][] frequency = findDigitFrequency(digits);

        System.out.println("\nDigit Frequency");

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i][1] > 0) {
                System.out.println(frequency[i][0] + " = "
                        + frequency[i][1]);
            }
        }

        sc.close();
    }
}
