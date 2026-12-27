package com.sid.leetcode.medium;

/**
 * LeetCode 29 - Divide Two Integers
 *
 * Problem definition:
 * Compute the integer quotient of a dividend divided by a divisor without using multiplication, division or modulo operators.
 *
 * Input:
 * Two signed 32-bit integers, dividend and divisor.
 *
 * Expected output:
 * Return the quotient truncated toward zero.
 *
 * Rules and constraints:
 * Clamp an overflow result to the maximum signed 32-bit integer. The divisor is non-zero in the problem input; negative values must be handled correctly.
 *
 * Example:
 * dividend = 10, divisor = 3
 * 3.
 *
 * Solution overview:
 * Repeatedly subtract the largest safely shifted divisor from the absolute dividend, then apply the sign. O(32) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/divide-two-integers/
 */
public class DivideTwoIntegers_29 {
    public int divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
            // Required 32-bit overflow behavior.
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
                quotient |=1L << bit;
            }
        }
        long signedResult = negative ? -quotient : quotient;
        return(int) signedResult;
    }

    public static void main(String[] args) {
        DivideTwoIntegers_29 solution = new DivideTwoIntegers_29();
        System.out.println(solution.divide(10, 3));
        // 3
        System.out.println(solution.divide(7, -3));
        // -2
    }
}
