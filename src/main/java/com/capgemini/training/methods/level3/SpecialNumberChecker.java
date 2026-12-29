package com.capgemini.training.methods.level3;

import java.util.Scanner;

class SpecialNumberChecker {

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static boolean isNeon(int number) {
        int square = number * number;
        int sum = 0;

        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }

        return sum == number;
    }

    public static boolean isSpy(int number) {
        int sum = 0;
        int product = 1;

        int temp = number;

        do {
            int digit = temp % 10;

            sum += digit;
            product *= digit;

            temp /= 10;
        } while (temp > 0);

        return sum == product;
    }

    public static boolean isAutomorphic(int number) {
        long square = (long) number * number;

        int temp = number;

        while (temp > 0) {
            if (temp % 10 != square % 10) {
                return false;
            }

            temp /= 10;
            square /= 10;
        }

        return true;
    }

    public static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        System.out.println("Prime Number = " + isPrime(number));
        System.out.println("Neon Number = " + isNeon(number));
        System.out.println("Spy Number = " + isSpy(number));
        System.out.println("Automorphic Number = " + isAutomorphic(number));
        System.out.println("Buzz Number = " + isBuzz(number));

        sc.close();
    }
}
