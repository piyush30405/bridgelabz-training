package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int count = 0;
        int temp = number;

        if (temp == 0) {
            count = 1;
        } else {
            if (temp < 0) {
                temp = -temp;
            }

            while (temp != 0) {
                temp /= 10;
                count++;
            }
        }

        System.out.println("Number of digits = " + count);

        input.close();
    }
}
