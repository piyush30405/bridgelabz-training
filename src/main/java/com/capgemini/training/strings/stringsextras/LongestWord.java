package com.capgemini.training.strings.stringsextras;

import java.util.Scanner;

class LongestWord {

    public static String findLongestWord(String sentence) {
        String[] words = sentence.trim().split("\\s+");

        String longest = "";

        for (String word : words) {
            String cleanedWord = word.replaceAll(
                    "^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");

            if (cleanedWord.length() > longest.length()) {
                longest = cleanedWord;
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String longest = findLongestWord(sentence);

        if (longest.isEmpty()) {
            System.out.println("No words found.");
        } else {
            System.out.println("Longest Word = " + longest);
            System.out.println("Length = " + longest.length());
        }

        sc.close();
    }
}
