package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class LowercaseComparison {

    public static String convertToLowercase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }

            result += ch;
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

        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String userDefinedResult = convertToLowercase(text);
        String builtInResult = text.toLowerCase();

        System.out.println("User-defined lowercase: " + userDefinedResult);
        System.out.println("Built-in lowercase: " + builtInResult);

        System.out.println("Comparison result: "
                + compareStrings(userDefinedResult, builtInResult));

        sc.close();
    }
}
