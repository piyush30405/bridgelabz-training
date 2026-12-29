package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println(number + " is not an Armstrong Number");
        } else {
            int originalNumber = number;
            int temp = number;
            int sum = 0;
            int digits = 0;

            if (temp == 0) {
                digits = 1;
            }

            while (temp != 0) {
                digits++;
                temp /= 10;
            }

            temp = number;

            while (temp != 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, digits);
                temp /= 10;
            }

            if (sum == originalNumber) {
                System.out.println(originalNumber + " is an Armstrong Number");
            } else {
                System.out.println(originalNumber + " is not an Armstrong Number");
            }
        }

        input.close();
    }
}
