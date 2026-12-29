package com.capgemini.training.methods.level2;

import java.util.Scanner;

class LeapYearMethod {

    public static boolean isLeapYear(int year) {
        if (year < 1582) {
            return false;
        }

        return year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if (year < 1582) {
            System.out.println("Year must be 1582 or later.");
        } else if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        sc.close();
    }
}
