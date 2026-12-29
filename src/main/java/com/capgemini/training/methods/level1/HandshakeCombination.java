package com.capgemini.training.methods.level1;

import java.util.Scanner;

class HandshakeCombination {

    public static int findMaximumHandshakes(int numberOfStudents) {
        return numberOfStudents * (numberOfStudents - 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Invalid number of students.");
        } else {
            System.out.println("Number of possible handshakes = "
                    + findMaximumHandshakes(numberOfStudents));
        }

        sc.close();
    }
}
