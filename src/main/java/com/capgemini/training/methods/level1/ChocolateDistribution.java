package com.capgemini.training.methods.level1;

import java.util.Scanner;

class ChocolateDistribution {

    public static int[] distributeChocolates(int chocolates, int children) {
        int chocolatesPerChild = chocolates / children;
        int remainingChocolates = chocolates % children;

        return new int[]{chocolatesPerChild, remainingChocolates};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int chocolates = sc.nextInt();

        System.out.print("Enter number of children: ");
        int children = sc.nextInt();

        if (chocolates < 0 || children <= 0) {
            System.out.println("Invalid input.");
        } else {
            int[] result = distributeChocolates(chocolates, children);

            System.out.println("Chocolates per child = " + result[0]);
            System.out.println("Remaining chocolates = " + result[1]);
        }

        sc.close();
    }
}
