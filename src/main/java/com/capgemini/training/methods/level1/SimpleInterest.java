package com.capgemini.training.methods.level1;

import java.util.Scanner;

class SimpleInterest {

    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate: ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time: ");
        double time = sc.nextDouble();

        double interest = calculateSimpleInterest(principal, rate, time);

        System.out.println("Simple Interest = " + interest);

        sc.close();
    }
}
