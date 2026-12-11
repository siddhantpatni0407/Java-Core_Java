package com.sid.basic_programs;

/** Reverse a string without using StringBuilder.reverse(). */
public class ReverseString {
    public static String reverse(String input) {
        if (input == null) {
            return null;
        }
        char[] characters = input.toCharArray();
        int left = 0;
        int right = characters.length - 1;
        while (left < right) {
            char temporary = characters[left];
            characters[left++] = characters[right];
            characters[right--] = temporary;
        }
        return new String(characters);
    }

    public static void main(String[] args) {
        System.out.println(reverse("Java Programming")); // gnimmargorP avaJ
    }
}
