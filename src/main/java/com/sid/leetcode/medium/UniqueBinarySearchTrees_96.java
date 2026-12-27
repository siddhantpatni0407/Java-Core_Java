package com.sid.leetcode.medium;

/**
 * LeetCode 96 - Unique Binary Search Trees
 *
 * Problem definition:
 * Count the structurally unique binary search trees that can be formed using the values from 1 through n.
 *
 * Input:
 * A non-negative integer n.
 *
 * Expected output:
 * Return the number of structurally unique binary search trees.
 *
 * Rules and constraints:
 * Each value from 1 through n is used exactly once. Different tree shapes count as different trees even when they contain the same values.
 *
 * Example:
 * n = 3
 * 5.
 *
 * Solution overview:
 * Use the Catalan-number dynamic programming recurrence by considering every value as the root. O(N squared) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/unique-binary-search-trees/
 */
public class UniqueBinarySearchTrees_96 {
    public int numTrees(int n) {
        if (n < 0)
            throw new IllegalArgumentException("n cannot be negative");
        long[] dp = new long[n + 1];
        dp[0] = 1;
        for (int nodes = 1; nodes <= n; nodes++)
            for (int root = 1; root <= nodes; root++)
                dp[nodes] += dp[root - 1] * dp[nodes - root];
        return Math.toIntExact(dp[n]);
    }

    public static void main(String[] args) {
        System.out.println(new UniqueBinarySearchTrees_96().numTrees(3));
        // 5
    }
}
