package com.sid.leetcode.medium;

/**
 * LeetCode 91 - Decode Ways
 *
 * Problem definition:
 * Count how many ways a digit string can be decoded into letters using the mapping 1 through 26 to A through Z.
 *
 * Input:
 * A string s containing decimal digits.
 *
 * Expected output:
 * Return the total number of valid decodings.
 *
 * Rules and constraints:
 * A decoding cannot begin a number with zero. A zero can only be part of a valid two-digit mapping such as 10 or 20; a standalone zero is invalid.
 *
 * Example:
 * s = "226"
 * 3, corresponding to 2-2-6, 22-6 and 2-26.
 *
 * Solution overview:
 * Use dynamic programming where each position considers a valid one-digit and two-digit decoding. O(N) time and O(1) space with rolling counts.
 *
 * Problem link:
 * https://leetcode.com/problems/decode-ways/
 */
public class DecodeWays_91 {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty())
            return 0;
        int n = s.length();
        if (s.charAt(0) == '0')
            return 0;
        int previousTwo = 1, previousOne = 1;
        for (int i = 1; i < n; i++) {
            int current = 0;
            char ch = s.charAt(i);
            if (ch >= '1' && ch <= '9')
                current += previousOne;
            int pair = (s.charAt(i - 1) - '0') * 10 + (ch - '0');
            if (pair >= 10 && pair <= 26)
                current += previousTwo;
            if (current == 0)
                return 0;
            previousTwo = previousOne;
            previousOne = current;
        }
        return previousOne;
    }

    public static void main(String[] args) {
        System.out.println(new DecodeWays_91().numDecodings("226"));
        // 3
    }
}
