package com.sid.leetcode.medium;

/**
 * LeetCode 7 - Reverse Integer.
 * Reverses decimal digits and returns zero when the reversed value
 * is outside the signed 32-bit integer range.
 *
 * Time: O(log10(|x|)), Space: O(1).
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
        return (int) reversed;
    }

    public static void main(String[] args) {
        ReverseInteger_7 solution = new ReverseInteger_7();
        System.out.println(solution.reverse(123));  // 321
        System.out.println(solution.reverse(-120)); // -21
        System.out.println(solution.reverse(1534236469)); // 0
    }
}
