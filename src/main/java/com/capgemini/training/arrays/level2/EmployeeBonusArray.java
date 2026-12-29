package com.capgemini.training.arrays.level2;

import java.util.Scanner;

class EmployeeBonusArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] salaries = new double[10];
        double[] bonuses = new double[10];
        double[] newSalaries = new double[10];
        int[] yearsOfService = new int[10];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Enter details for Employee " + (i + 1));

            System.out.print("Enter salary: ");
            salaries[i] = input.nextDouble();

            while (salaries[i] < 0) {
                System.out.print("Invalid salary. Enter again: ");
                salaries[i] = input.nextDouble();
            }

            System.out.print("Enter years of service: ");
            yearsOfService[i] = input.nextInt();

            while (yearsOfService[i] < 0) {
                System.out.print("Invalid service years. Enter again: ");
                yearsOfService[i] = input.nextInt();
            }

            if (yearsOfService[i] > 5) {
                bonuses[i] = salaries[i] * 0.05;
            } else if (yearsOfService[i] < 5) {
                bonuses[i] = salaries[i] * 0.02;
            } else {
                bonuses[i] = 0;
            }

            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        System.out.println("\nEmployee Salary Details");

        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Employee " + (i + 1));
            System.out.println("Old Salary = " + salaries[i]);
            System.out.println("Years of Service = " + yearsOfService[i]);
            System.out.println("Bonus = " + bonuses[i]);
            System.out.println("New Salary = " + newSalaries[i]);
        }

        System.out.println("\nTotal Old Salary = " + totalOldSalary);
        System.out.println("Total Bonus = " + totalBonus);
        System.out.println("Total New Salary = " + totalNewSalary);

        input.close();
    }
}
