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
        if (str == null || str.isEmpty()) {
            return 0;
        }
        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < str.length(); right++) {
            char current = str.charAt(right);
            while (set.contains(current)) {
                set.remove(str.charAt(left));
                left++;
            }
            set.add(current);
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
        if (str == null || str.isEmpty()) {
            return result;
        }
        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < str.length(); right++) {
            char current = str.charAt(right);
            while (set.contains(current)) {
                set.remove(str.charAt(left));
                left++;
            }
            set.add(current);
            int currentLength = right - left + 1;
            if (currentLength > maxLength) {
                maxLength = currentLength;
                result.clear();
                result.add(str.substring(left, right + 1));
            } else if (currentLength == maxLength) {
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
