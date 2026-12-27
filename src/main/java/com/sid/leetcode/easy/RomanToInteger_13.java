package com.sid.leetcode.easy;

import java.util.Map;

/**
 * LeetCode 13 - Roman to Integer
 *
 * Problem definition:
 * Convert a valid Roman numeral string into its integer value.
 *
 * Input:
 * A valid Roman numeral string s.
 *
 * Expected output:
 * Return the integer represented by s.
 *
 * Rules and constraints:
 * Roman symbols have fixed values. A smaller symbol before a larger symbol is subtracted; otherwise values are added. The input follows valid Roman numeral ordering.
 *
 * Example:
 * s = "MCMXCIV"
 * 1994.
 *
 * Solution overview:
 * Scan from left to right and subtract a value when it is smaller than the following symbol. O(N) time and O(1) auxiliary space.
 *
 * Problem link:
 * https://leetcode.com/problems/roman-to-integer/
 */
public class RomanToInteger_13 {
    private static final Map<Character, Integer> VALUES = Map.of('I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000);
    public int romanToInt(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("Roman numeral must not be null or empty");
        }
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            Integer current = VALUES.get(s.charAt(i));
            if (current == null) {
                throw new IllegalArgumentException("Invalid Roman numeral symbol: " + s.charAt(i));
            }
            if (i + 1 < s.length()) {
                Integer next = VALUES.get(s.charAt(i + 1));
                if (next == null) {
                    throw new IllegalArgumentException("Invalid Roman numeral symbol: " + s.charAt(i + 1));
                }
                total += current < next ? -current : current;
            } else {
                total += current;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(new RomanToInteger_13().romanToInt("MCMXCIV"));
        // 1994
    }
}
