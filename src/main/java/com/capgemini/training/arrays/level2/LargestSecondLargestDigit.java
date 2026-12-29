package com.capgemini.training.arrays.level2;

import java.util.Scanner;

class LargestSecondLargestDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            input.close();
            return;
        }

        int[] digits = new int[10];

        int index = 0;
        int temp = number;

        while (temp > 0) {
            if (index == digits.length) {
                break;
            }

            digits[index] = temp % 10;
            temp /= 10;
            index++;
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest
                    && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        if (secondLargest == -1) {
            System.out.println("No distinct second largest digit exists.");
        } else {
            System.out.println("Largest digit = " + largest);
            System.out.println("Second largest digit = " + secondLargest);
        }

        input.close();
    }
}
