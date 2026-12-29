package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        double bonus = 0;

        if (yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        System.out.println("Employee salary = INR " + salary);
        System.out.println("Years of service = " + yearsOfService);
        System.out.println("Bonus amount = INR " + bonus);

        input.close();
    }
}
