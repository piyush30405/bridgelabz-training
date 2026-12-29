package com.capgemini.training.strings.stringsextras;

import java.util.Scanner;

class StringWordReplacement {

    public static String replaceWord(
            String sentence, String oldWord, String newWord) {
        if (oldWord.isEmpty()) {
            return sentence;
        }

        String result = "";
        int index = 0;

        while (index < sentence.length()) {
            if (sentence.startsWith(oldWord, index)) {
                result += newWord;
                index += oldWord.length();
            } else {
                result += sentence.charAt(index);
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.print("Enter the word to replace: ");
        String oldWord = sc.nextLine();

        System.out.print("Enter the replacement word: ");
        String newWord = sc.nextLine();

        String result = replaceWord(sentence, oldWord, newWord);

        System.out.println("Modified Sentence = " + result);

        sc.close();
    }
}
