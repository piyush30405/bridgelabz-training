package com.capgemini.training.practiceproblems;

import java.util.Scanner;

class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter second number: ");
        int secondNumber = input.nextInt();

        int sum = firstNumber + secondNumber;

        System.out.println("Sum = " + sum);

        input.close();
    }
}
