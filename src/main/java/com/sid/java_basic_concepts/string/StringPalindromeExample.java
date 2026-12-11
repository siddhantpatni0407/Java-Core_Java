package com.sid.java_basic_concepts.string;

/**
 * Checks a palindrome while ignoring case and non-letter/digit characters.
 */
public class StringPalindromeExample {
    public static boolean isPalindrome(String value) {
        if (value == null) return false;
        String normalized = value.replaceAll("[^\\p{Alnum}]", "").toLowerCase();
        int left = 0, right = normalized.length() - 1;
        while (left < right) if (normalized.charAt(left++) != normalized.charAt(right--)) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
    }
}