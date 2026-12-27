package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 89 - Gray Code
 *
 * Problem definition:
 * Generate a sequence of 2 to the power n integers representing all n-bit Gray code values.
 *
 * Input:
 * A non-negative integer n specifying the number of bits.
 *
 * Expected output:
 * Return a list containing a valid Gray code sequence.
 *
 * Rules and constraints:
 * Each value is in the range 0 through 2^n - 1. Adjacent values, including the first and last in the cyclic sequence, differ in exactly one bit; the sequence begins with zero.
 *
 * Example:
 * n = 2
 * [0, 1, 3, 2].
 *
 * Solution overview:
 * Build the reflected Gray code by prefixing the next high bit to the existing sequence in reverse order. O(2^N) time and O(2^N) output space.
 *
 * Problem link:
 * https://leetcode.com/problems/gray-code/
 */
public class GrayCode_89 {
    public List<Integer> grayCode(int n) {
        if (n < 0 || n > 16)
            throw new IllegalArgumentException("n must be between 0 and 16");
        List<Integer> result = new ArrayList<>();
        result.add(0);
        for (int bit = 0; bit < n; bit++) {
            int prefix = 1 << bit;
            for (int i = result.size() - 1; i >= 0; i--)
                result.add(prefix | result.get(i));
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(new GrayCode_89().grayCode(2));
    }
}
