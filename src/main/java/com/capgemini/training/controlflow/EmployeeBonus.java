package com.capgemini.training.controlflow;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        double bonus = 0;

        if (yearsOfService > 5) {
            bonus = salary * 5 / 100;
        }

        System.out.println("Employee Salary: INR " + salary);
        System.out.println("Years of Service: " + yearsOfService);
        System.out.println("Bonus Amount: INR " + bonus);

        input.close();
    }
}
