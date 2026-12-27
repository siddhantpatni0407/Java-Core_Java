package com.sid.leetcode.medium;

/**
 * LeetCode 7 - Reverse Integer
 *
 * Problem definition:
 * Reverse the decimal digits of a signed 32-bit integer while preserving its sign.
 *
 * Input:
 * A signed 32-bit integer x.
 *
 * Expected output:
 * Return the reversed integer, or zero if the result is outside the signed 32-bit range.
 *
 * Rules and constraints:
 * Leading zeroes in the reversed representation disappear. Overflow must not wrap around.
 *
 * Example:
 * x = -120
 * -21.
 *
 * Solution overview:
 * Extract digits with remainder and division while checking the 32-bit bounds. O(log10(|x|)) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/reverse-integer/
 */
public class ReverseInteger_7 {
    public int reverse(int x) {
        long reversed = 0;
        int remaining = x;
        while (remaining != 0) {
            int digit = remaining % 10;
            reversed = reversed * 10 + digit;
            if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) {
                return 0;
            }
            remaining /= 10;
        }
        return(int) reversed;
    }

    public static void main(String[] args) {
        ReverseInteger_7 solution = new ReverseInteger_7();
        System.out.println(solution.reverse(123));
        // 321
        System.out.println(solution.reverse(-120));
        // -21
        System.out.println(solution.reverse(1534236469));
        // 0
    }
}
