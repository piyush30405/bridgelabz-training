package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class PalindromeCheck {

    public static boolean palindromeUsingLoop(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    public static boolean palindromeUsingRecursion(
            String text, int start, int end) {
        if (start >= end) {
            return true;
        }

        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }

        return palindromeUsingRecursion(text, start + 1, end - 1);
    }

    public static char[] reverseString(String text) {
        char[] reversed = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            reversed[i] = text.charAt(text.length() - 1 - i);
        }

        return reversed;
    }

    public static boolean palindromeUsingArrays(String text) {
        char[] original = text.toCharArray();
        char[] reversed = reverseString(text);

        if (original.length != reversed.length) {
            return false;
        }

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reversed[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        boolean result1 = palindromeUsingLoop(text);

        boolean result2 = palindromeUsingRecursion(
                text, 0, text.length() - 1);

        boolean result3 = palindromeUsingArrays(text);

        System.out.println("Using loop: " + result1);
        System.out.println("Using recursion: " + result2);
        System.out.println("Using character arrays: " + result3);

        sc.close();
    }
}
