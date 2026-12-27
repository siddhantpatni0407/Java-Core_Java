package com.sid.leetcode.easy;

/**
 * LeetCode 66 - Plus One
 *
 * Problem definition:
 * Add one to a non-negative integer represented by its decimal digits.
 *
 * Input:
 * An array digits where the most significant digit is first and each element is one decimal digit.
 *
 * Expected output:
 * Return a new digit array representing the incremented integer.
 *
 * Rules and constraints:
 * The input contains no leading zeroes except for the representation of zero. Carry may increase the number of digits by one.
 *
 * Example:
 * digits = [9, 9, 9]
 * [1, 0, 0, 0].
 *
 * Solution overview:
 * Propagate carry from the least significant digit toward the front; allocate an extra leading digit only if every digit was nine. O(N) time and O(N) result space.
 *
 * Problem link:
 * https://leetcode.com/problems/plus-one/
 */
public class PlusOne_66 {
    public int[] plusOne(int[] digits) {
        if (digits == null || digits.length == 0)
            throw new IllegalArgumentException("Digits required");
        int[] result = digits.clone();
        for (int i = result.length - 1; i >= 0; i--) {
            if (result[i] < 0 || result[i] > 9)
                throw new IllegalArgumentException("Each value must be a digit");
            if (result[i] < 9) {
                result[i]++;
                return result;
            }
            result[i] = 0;
        }
        int[] expanded = new int[result.length + 1];
        expanded[0] = 1;
        return expanded;
    }

    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(new PlusOne_66().plusOne(new int[]{
            9,
            9,
            9
        }
        )));
        // [1,0,0,0]
    }
}
