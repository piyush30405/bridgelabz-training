package com.capgemini.training.strings.stringsextras;

import java.util.Scanner;

class SubstringOccurrences {

    public static int countOccurrences(String str, String sub) {
        int count = 0;

        if (sub.isEmpty()) {
            return 0;
        }

        for (int i = 0; i <= str.length() - sub.length(); i++) {
            if (str.substring(i, i + sub.length()).equals(sub)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the main string: ");
        String str = sc.nextLine();

        System.out.print("Enter the substring: ");
        String sub = sc.nextLine();

        int count = countOccurrences(str, sub);

        System.out.println("Substring Occurrences = " + count);

        sc.close();
    }
}
