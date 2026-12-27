package com.sid.leetcode.medium;

/**
 * LeetCode 50 - Pow(x, n)
 *
 * Problem definition:
 * Compute the value of a floating-point number x raised to an integer exponent n.
 *
 * Input:
 * A floating-point base x and a signed 32-bit integer exponent n.
 *
 * Expected output:
 * Return x raised to the power n as a floating-point value.
 *
 * Rules and constraints:
 * The exponent may be negative or equal to the minimum 32-bit integer. Negative exponents represent the reciprocal power; handle exponent magnitude safely.
 *
 * Example:
 * x = 2.0, n = -2
 * 0.25.
 *
 * Solution overview:
 * Use exponentiation by squaring and a long exponent to safely handle the minimum integer. O(log |N|) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/powx-n/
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
            exponent >>=1;
        }
        return result;
    }

    public static void main(String[] args) {
        PowXN_50 solution = new PowXN_50();
        System.out.println(solution.myPow(2.0, 10));
        // 1024.0
        System.out.println(solution.myPow(2.0, -2));
        // 0.25
    }
}
