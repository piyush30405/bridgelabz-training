package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter bonus: ");
        double bonus = input.nextDouble();

        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary);
        System.out.println("The bonus is INR " + bonus);
        System.out.println("Total Income is INR " + totalIncome);

        input.close();
    }
}
