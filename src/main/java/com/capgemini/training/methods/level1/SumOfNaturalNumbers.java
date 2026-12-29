package com.capgemini.training.methods.level1;

import java.util.Scanner;

class SumOfNaturalNumbers {

    public static int calculateSum(int number) {
        int sum = 0;

        for (int i = 1; i <= number; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 1) {
            System.out.println("Enter a positive integer.");
        } else {
            int sum = calculateSum(number);
            System.out.println("Sum of first " + number
                    + " natural numbers = " + sum);
        }

        sc.close();
    }
}
