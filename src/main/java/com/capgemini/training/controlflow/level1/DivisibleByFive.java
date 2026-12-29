package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

class DivisibleByFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number % 5 == 0) {
            System.out.println("The number " + number + " is divisible by 5");
        } else {
            System.out.println("The number " + number + " is not divisible by 5");
        }

        input.close();
    }
}
