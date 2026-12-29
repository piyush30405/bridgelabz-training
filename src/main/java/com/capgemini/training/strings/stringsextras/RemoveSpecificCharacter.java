package com.capgemini.training.strings.stringsextras;

import java.util.Scanner;

class RemoveSpecificCharacter {

    public static String removeCharacter(String str, char target) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch != target) {
                result += ch;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter character to remove: ");
        char target = sc.nextLine().charAt(0);

        String result = removeCharacter(str, target);

        System.out.println("Modified String = " + result);

        sc.close();
    }
}
