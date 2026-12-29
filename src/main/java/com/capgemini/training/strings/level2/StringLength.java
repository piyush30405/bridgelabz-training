package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StringLength {

    public static int findLength(String text) {
        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        int userLength = findLength(text);
        int builtInLength = text.length();

        System.out.println("User-defined length: " + userLength);
        System.out.println("Built-in length: " + builtInLength);

        sc.close();
    }
}
