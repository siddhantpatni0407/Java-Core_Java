package com.sid.leetcode.medium;

/**
 * LeetCode 50 - Pow(x, n).
 * Uses exponentiation by squaring, halving the exponent at each step.
 * A long exponent safely handles Integer.MIN_VALUE when negated.
 *
 * Time: O(log |N|), Space: O(1).
 */
public class PowXN_50 {

    public double myPow(double x, int n) {
        long exponent = n;
        if (exponent < 0) {
            x = 1.0 / x;
            exponent = -exponent;
        }

        double result = 1.0;
        while (exponent > 0) {
            if ((exponent & 1L) == 1L) {
                result *= x;
            }
            x *= x;
            exponent >>= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        PowXN_50 solution = new PowXN_50();
        System.out.println(solution.myPow(2.0, 10)); // 1024.0
        System.out.println(solution.myPow(2.0, -2)); // 0.25
    }
}
