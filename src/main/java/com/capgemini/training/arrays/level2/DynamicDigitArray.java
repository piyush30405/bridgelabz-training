package com.capgemini.training.arrays.level2;

import java.util.Scanner;

class DynamicDigitArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        long number = input.nextLong();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            input.close();
            return;
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        int index = 0;
        long temp = number;

        while (temp > 0) {
            if (index == maxDigit) {
                maxDigit += 10;

                int[] tempArray = new int[maxDigit];

                for (int i = 0; i < digits.length; i++) {
                    tempArray[i] = digits[i];
                }

                digits = tempArray;
            }

            digits[index] = (int) (temp % 10);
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

        System.out.println("Largest digit = " + largest);

        if (secondLargest == -1) {
            System.out.println("No distinct second largest digit exists.");
        } else {
            System.out.println("Second largest digit = " + secondLargest);
        }

        System.out.println("Total digits stored = " + index);
        System.out.println("Final array capacity = " + maxDigit);

        input.close();
    }
}
