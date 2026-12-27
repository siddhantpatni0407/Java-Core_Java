package com.sid.leetcode.hard;

/**
 * LeetCode 60 - Permutation Sequence
 *
 * Problem definition:
 * Find the kth permutation in lexicographic order among all permutations of the integers from 1 through n.
 *
 * Input:
 * Integers n and k, where n is within the supported range 1 through 9 and k is one-based.
 *
 * Expected output:
 * Return the kth permutation as a string of digits.
 *
 * Rules and constraints:
 * Permutations are ordered lexicographically and each integer from 1 through n appears exactly once. k is guaranteed to identify an existing permutation.
 *
 * Example:
 * n = 3, k = 3
 * "213".
 *
 * Solution overview:
 * Use factorial-number-system blocks to select each next digit directly without generating all permutations. O(N squared) time with list removal and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/permutation-sequence/
 */
public class PermutationSequence_60 {
    public String getPermutation(int n, int k) {
        if (n < 1 || n > 9)
            throw new IllegalArgumentException("n must be between 1 and 9");
        int[] factorial = new int[n + 1];
        factorial[0] = 1;
        for (int i = 1; i <= n; i++)
            factorial[i] = factorial[i - 1] * i;
        if (k < 1 || k > factorial[n])
            throw new IllegalArgumentException("k is out of range");
        java.util.List<Integer> numbers = new java.util.ArrayList<>();
        for (int i = 1; i <= n; i++)
            numbers.add(i);
        int index = k - 1;
        StringBuilder result = new StringBuilder();
        for (int remaining = n; remaining > 0; remaining--) {
            int block = factorial[remaining - 1];
            int selected = index / block;
            result.append(numbers.remove(selected));
            index %= block;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(new PermutationSequence_60().getPermutation(3, 3));
        // 213
    }
}
