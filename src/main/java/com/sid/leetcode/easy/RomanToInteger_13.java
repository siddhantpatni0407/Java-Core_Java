package com.sid.leetcode.easy;

import java.util.Map;

/**
 * LeetCode 13 - Roman to Integer.
 * A symbol is subtracted when it is smaller than the symbol immediately
 * after it; otherwise it is added.
 *
 * Time: O(N), Space: O(1).
 */
public class RomanToInteger_13 {

    private static final Map<Character, Integer> VALUES = Map.of(
            'I', 1, 'V', 5, 'X', 10, 'L', 50,
            'C', 100, 'D', 500, 'M', 1000
    );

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
        System.out.println(new RomanToInteger_13().romanToInt("MCMXCIV")); // 1994
    }
}
