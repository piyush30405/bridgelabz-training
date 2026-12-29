package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class SubstringComparison {

    public static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.print("Enter starting index: ");
        int start = sc.nextInt();

        System.out.print("Enter ending index: ");
        int end = sc.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid substring indexes.");
        } else {
            String userSubstring = createSubstring(text, start, end);
            String builtInSubstring = text.substring(start, end);

            System.out.println("User-defined substring: " + userSubstring);
            System.out.println("Built-in substring: " + builtInSubstring);
            System.out.println("Comparison result: "
                    + compareStrings(userSubstring, builtInSubstring));
        }

        sc.close();
    }
}
