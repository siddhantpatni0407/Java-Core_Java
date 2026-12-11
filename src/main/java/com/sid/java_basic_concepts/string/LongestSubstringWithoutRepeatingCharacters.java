package com.sid.java_basic_concepts.string;

import java.util.HashMap;
import java.util.Map;

/**
 * Finds the length of the longest substring without repeating characters.
 */
public class LongestSubstringWithoutRepeatingCharacters {
    public static int lengthOfLongestSubstring(String value) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0, maximum = 0;
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (lastSeen.containsKey(ch)) start = Math.max(start, lastSeen.get(ch) + 1);
            lastSeen.put(ch, i);
            maximum = Math.max(maximum, i - start + 1);
        }
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb"));
    }
}