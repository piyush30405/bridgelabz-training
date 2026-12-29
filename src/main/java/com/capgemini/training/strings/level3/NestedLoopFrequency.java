package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class NestedLoopFrequency {

    public static String[] findFrequency(String text) {
        char[] characters = text.toCharArray();
        int[] frequency = new int[characters.length];

        for (int i = 0; i < characters.length; i++) {
            frequency[i] = 1;

            if (characters[i] == '\0') {
                continue;
            }

            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequency[i]++;
                    characters[j] = '\0';
                }
            }
        }

        int count = 0;

        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '\0') {
                count++;
            }
        }

        String[] result = new String[count];
        int index = 0;

        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '\0') {
                result[index++] = characters[i] + " : " + frequency[i];
            }
        }

        return result;
    }

    public static void displayResults(String[] result) {
        System.out.println("Character Frequencies");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[] result = findFrequency(text);

        displayResults(result);

        sc.close();
    }
}
