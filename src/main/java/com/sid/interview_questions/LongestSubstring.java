package com.sid.interview_questions;

import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

public class LongestSubstring {

    /**
     * Returns the length of the longest substring
     * without repeating characters.
     */
    public static int getLongestSubstringLength(String str) {
        // Handle null or empty input
        if (str == null || str.isEmpty()) {
            return 0;
        }
        // Stores unique characters in the current window
        Set<Character> set = new HashSet<>();
        // Left pointer represents the start of the window
        int left = 0;
        // Stores the maximum substring length found so far
        int maxLength = 0;
        // Right pointer expands the window one character at a time
        for (int right = 0; right < str.length(); right++) {
            char current = str.charAt(right);
            // If the current character already exists,
            // shrink the window from the left until it becomes unique
            while (set.contains(current)) {
                set.remove(str.charAt(left));
                left++;
            }
            // Add the current character to the window
            set.add(current);
            // Calculate the current window length and update maximum
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    /**
     * Returns all longest substrings
     * without repeating characters.
     */
    public static List<String> getLongestSubstrings(String str) {
        List<String> result = new ArrayList<>();
        // Handle null or empty input
        if (str == null || str.isEmpty()) {
            return result;
        }
        // Stores unique characters in the current window
        Set<Character> set = new HashSet<>();
        // Left pointer represents the start of the window
        int left = 0;
        // Stores the maximum substring length found so far
        int maxLength = 0;
        // Right pointer expands the window one character at a time
        for (int right = 0; right < str.length(); right++) {
            char current = str.charAt(right);
            // Remove characters from the left until
            // the current character becomes unique
            while (set.contains(current)) {
                set.remove(str.charAt(left));
                left++;
            }
            // Add the current character to the window
            set.add(current);
            // Calculate the current window length
            int currentLength = right - left + 1;

            // Found a new longest substring
            if (currentLength > maxLength) {
                maxLength = currentLength;
                // Remove previously found shorter substrings
                result.clear();
                // Add the new longest substring
                result.add(str.substring(left, right + 1));
            }
            // Found another substring with the same maximum length
            else if (currentLength == maxLength) {
                result.add(str.substring(left, right + 1));
            }
        }
        return result;
    }

    public static void main(String[] args) {

        String str = "abcadbcbb";

        int length = getLongestSubstringLength(str);

        List<String> substrings = getLongestSubstrings(str);

        System.out.println("Input String: " + str);
        System.out.println("Longest Substring Length: " + length);
        System.out.println("Longest Substrings: " + substrings);
    }
}
