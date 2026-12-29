package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

class YoungestTallest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        int youngestAge = amarAge;
        String youngest = "Amar";

        if (akbarAge < youngestAge) {
            youngestAge = akbarAge;
            youngest = "Akbar";
        }

        if (anthonyAge < youngestAge) {
            youngestAge = anthonyAge;
            youngest = "Anthony";
        }

        double tallestHeight = amarHeight;
        String tallest = "Amar";

        if (akbarHeight > tallestHeight) {
            tallestHeight = akbarHeight;
            tallest = "Akbar";
        }

        if (anthonyHeight > tallestHeight) {
            tallestHeight = anthonyHeight;
            tallest = "Anthony";
        }

        System.out.println("Youngest friend is " + youngest
                + " with age " + youngestAge);

        System.out.println("Tallest friend is " + tallest
                + " with height " + tallestHeight);

        input.close();
    }
}
