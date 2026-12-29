package com.capgemini.training.arrays.level1;

import java.util.Scanner;

class MultiplicationTableArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int[] multiplicationResults = new int[10];

        for (int i = 0; i < multiplicationResults.length; i++) {
            multiplicationResults[i] = number * (i + 1);
        }

        for (int i = 0; i < multiplicationResults.length; i++) {
            System.out.println(number + " * " + (i + 1)
                    + " = " + multiplicationResults[i]);
        }

        input.close();
    }
}
