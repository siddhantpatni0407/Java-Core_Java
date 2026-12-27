package com.sid.leetcode.medium;

/**
 * LeetCode 29 - Divide Two Integers.
 * Performs division using shifts and subtraction, without /, * or %.
 *
 * Time: O(log |dividend|), Space: O(1).
 */
public class DivideTwoIntegers_29 {

    public int divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE; // Required 32-bit overflow behavior.
        }

        boolean negative = (dividend < 0) ^ (divisor < 0);
        long remaining = Math.abs((long) dividend);
        long positiveDivisor = Math.abs((long) divisor);
        long quotient = 0;

        // Greedily subtract the largest shifted divisor that still fits.
        for (int bit = 31; bit >= 0; bit--) {
            long candidate = positiveDivisor << bit;
            if (candidate <= remaining) {
                remaining -= candidate;
                quotient |= 1L << bit;
            }
        }

        long signedResult = negative ? -quotient : quotient;
        return (int) signedResult;
    }

    public static void main(String[] args) {
        DivideTwoIntegers_29 solution = new DivideTwoIntegers_29();
        System.out.println(solution.divide(10, 3)); // 3
        System.out.println(solution.divide(7, -3)); // -2
    }
}
