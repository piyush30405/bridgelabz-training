package com.capgemini.training.arrays.level1;

import java.util.Scanner;

class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int[] results = new int[4];

        for (int i = 0; i < results.length; i++) {
            results[i] = number * (i + 6);
        }

        for (int i = 0; i < results.length; i++) {
            System.out.println(number + " * " + (i + 6)
                    + " = " + results[i]);
        }

        input.close();
    }
}
