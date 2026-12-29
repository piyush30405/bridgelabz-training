package com.capgemini.training.methods.level1;

import java.util.Scanner;

class MaximumHandshakes {

    public static int calculateHandshakes(int students) {
        return students * (students - 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        if (students < 0) {
            System.out.println("Invalid number of students.");
        } else {
            int handshakes = calculateHandshakes(students);
            System.out.println("Maximum number of handshakes = " + handshakes);
        }

        sc.close();
    }
}
