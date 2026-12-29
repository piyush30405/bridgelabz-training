package com.capgemini.training.methods.level3;

import java.util.Scanner;

class NumberChecker {

    public static int countDigits(int number) {
        int count = 0;

        do {
            count++;
            number /= 10;
        } while (number > 0);

        return count;
    }

    public static int[] storeDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    public static boolean isDuckNumber(int[] digits) {
        for (int digit : digits) {
            if (digit != 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean isArmstrongNumber(int number, int[] digits) {
        int sum = 0;
        int power = digits.length;

        for (int digit : digits) {
            sum += (int) Math.pow(digit, power);
        }

        return sum == number;
    }

    public static int[] findLargestDigits(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int digit : digits) {
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit != largest) {
                secondLargest = digit;
            }
        }

        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallestDigits(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int digit : digits) {
            if (digit < smallest) {
                secondSmallest = smallest;
                smallest = digit;
            } else if (digit < secondSmallest && digit != smallest) {
                secondSmallest = digit;
            }
        }

        return new int[]{smallest, secondSmallest};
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

        int count = countDigits(number);
        int[] digits = storeDigits(number);

        System.out.println("Number of digits = " + count);

        System.out.print("Digits = ");

        for (int digit : digits) {
            System.out.print(digit + " ");
        }

        System.out.println();

        System.out.println("Duck Number = " + isDuckNumber(digits));

        System.out.println("Armstrong Number = "
                + isArmstrongNumber(number, digits));

        int[] largest = findLargestDigits(digits);
        int[] smallest = findSmallestDigits(digits);

        System.out.println("Largest Digit = " + largest[0]);

        if (largest[1] == Integer.MIN_VALUE) {
            System.out.println("No distinct second largest digit.");
        } else {
            System.out.println("Second Largest Digit = " + largest[1]);
        }

        System.out.println("Smallest Digit = " + smallest[0]);

        if (smallest[1] == Integer.MAX_VALUE) {
            System.out.println("No distinct second smallest digit.");
        } else {
            System.out.println("Second Smallest Digit = " + smallest[1]);
        }

        sc.close();
    }
}
