package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class ShortestLongestWord {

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

    public static String[] findShortestLongest(String[] words) {
        String shortest = words[0];
        String longest = words[0];

        for (int i = 1; i < words.length; i++) {
            int currentLength = findLength(words[i]);

            if (currentLength < findLength(shortest)) {
                shortest = words[i];
            }

            if (currentLength > findLength(longest)) {
                longest = words[i];
            }
        }

        return new String[]{shortest, longest};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitText(text);

        if (words.length == 0) {
            System.out.println("No words found.");
        } else {
            String[] result = findShortestLongest(words);

            System.out.println("Shortest word: " + result[0]);
            System.out.println("Longest word: " + result[1]);
        }

        sc.close();
    }
}
