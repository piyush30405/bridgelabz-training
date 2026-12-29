package com.capgemini.training.strings.stringsextras;

import java.util.Scanner;

class MostFrequentCharacter {

    public static char findMostFrequentCharacter(String str) {
        int maxFrequency = 0;
        char mostFrequent = '\0';

        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);

            if (str.indexOf(current) != i) {
                continue;
            }

            int frequency = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == current) {
                    frequency++;
                }
            }

            if (frequency > maxFrequency) {
                maxFrequency = frequency;
                mostFrequent = current;
            }
        }

        return mostFrequent;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        if (str.isEmpty()) {
            System.out.println("String cannot be empty.");
        } else {
            char result = findMostFrequentCharacter(str);

            System.out.println("Most Frequent Character = '" + result + "'");
        }

        sc.close();
    }
}
