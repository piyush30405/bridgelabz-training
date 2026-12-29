package com.capgemini.training.controlflow.level3;

import java.time.LocalDate;

class DayOfWeek {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        try {
            int month = Integer.parseInt(args[0]);
            int day = Integer.parseInt(args[1]);
            int year = Integer.parseInt(args[2]);

            LocalDate date = LocalDate.of(year, month, day);

            int dayNumber = date.getDayOfWeek().getValue() % 7;

            System.out.println("Day of the week = " + dayNumber);
        } catch (Exception e) {
            System.out.println("Invalid date entered.");
        }
    }
}
