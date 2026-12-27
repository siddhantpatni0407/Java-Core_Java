package com.sid.leetcode.easy;

/**
 * LeetCode 69 - Sqrt(x)
 *
 * Problem definition:
 * Compute the integer square root of a non-negative integer without using a built-in exponent or square-root function.
 *
 * Input:
 * A non-negative integer x.
 *
 * Expected output:
 * Return the greatest integer r such that r squared is not greater than x.
 *
 * Rules and constraints:
 * The result is the floor of the mathematical square root. Avoid integer overflow when testing candidate squares.
 *
 * Example:
 * x = 8
 * 2.
 *
 * Solution overview:
 * Use binary search over possible roots and calculate squares using a wider integer type. O(log X) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/sqrtx/
 */
public class SqrtX_69 {
    public int mySqrt(int x) {
        if (x < 0)
            throw new IllegalArgumentException("x must be non-negative");
        int left = 0, right = Math.min(x, 46340), answer = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long) mid * mid;
            if (square <= x) {
                answer = mid;
                left = mid + 1;
            } else right = mid - 1;
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(new SqrtX_69().mySqrt(8));
        // 2
    }
}
