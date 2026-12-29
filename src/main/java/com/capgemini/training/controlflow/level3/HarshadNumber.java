package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

class HarshadNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Enter a positive integer.");
        } else {
            int originalNumber = number;
            int sum = 0;

            while (number != 0) {
                int digit = number % 10;
                sum += digit;
                number /= 10;
            }

            if (originalNumber % sum == 0) {
                System.out.println(originalNumber + " is a Harshad Number");
            } else {
                System.out.println(originalNumber + " is not a Harshad Number");
            }
        }

        input.close();
    }
}
