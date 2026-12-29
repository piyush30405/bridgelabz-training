package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StringSplitComparison {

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

    public static String[] splitText(String text) {
        int length = findLength(text);
        int wordCount = 0;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ' &&
                (i == 0 || text.charAt(i - 1) == ' ')) {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int index = 0;
        String word = "";

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);

            if (ch != ' ') {
                word += ch;
            } else if (!word.isEmpty()) {
                words[index++] = word;
                word = "";
            }
        }

        if (!word.isEmpty()) {
            words[index] = word;
        }

        return words;
    }

    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] userWords = splitText(text);
        String[] builtInWords = text.trim().split("\\s+");

        System.out.println("User-defined words:");

        for (String word : userWords) {
            System.out.println(word);
        }

        System.out.println("Built-in words:");

        for (String word : builtInWords) {
            System.out.println(word);
        }

        System.out.println("Comparison result: "
                + compareArrays(userWords, builtInWords));

        sc.close();
    }
}
