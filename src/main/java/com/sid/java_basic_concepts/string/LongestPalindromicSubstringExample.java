package com.sid.java_basic_concepts.string;

/**
 * Finds a longest palindromic substring by expanding around each center.
 */
public class LongestPalindromicSubstringExample {
    public static String longestPalindrome(String value) {
        if (value == null || value.length() < 2) return value;
        int bestStart = 0, bestLength = 1;
        for (int center = 0; center < value.length(); center++) {
            int odd = expand(value, center, center);
            int even = expand(value, center, center + 1);
            int length = Math.max(odd, even);
            if (length > bestLength) {
                bestLength = length;
                bestStart = center - (length - 1) / 2;
            }
        }
        return value.substring(bestStart, bestStart + bestLength);
    }

    private static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad"));
    }
}