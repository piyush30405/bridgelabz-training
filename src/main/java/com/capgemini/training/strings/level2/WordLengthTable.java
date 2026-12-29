package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class WordLengthTable {

    public static String[] splitText(String text) {
        String[] temp = new String[text.length()];
        int count = 0;
        String word = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch != ' ') {
                word += ch;
            } else if (!word.isEmpty()) {
                temp[count++] = word;
                word = "";
            }
        }

        if (!word.isEmpty()) {
            temp[count++] = word;
        }

        String[] words = new String[count];

        for (int i = 0; i < count; i++) {
            words[i] = temp[i];
        }

        return words;
    }

    public static int findLength(String word) {
        int count = 0;

        try {
            while (true) {
                word.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    public static String[][] createWordTable(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }

        return result;
    }

    public static void displayTable(String[][] result) {
        System.out.printf("%-15s %-10s%n", "Word", "Length");

        for (int i = 0; i < result.length; i++) {
            System.out.printf("%-15s %-10d%n",
                    result[i][0], Integer.parseInt(result[i][1]));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitText(text);
        String[][] result = createWordTable(words);

        displayTable(result);

        sc.close();
    }
}
