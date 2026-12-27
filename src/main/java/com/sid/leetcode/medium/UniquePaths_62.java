package com.sid.leetcode.medium;

/**
 * LeetCode 62 - Unique Paths
 *
 * Problem definition:
 * Count the number of distinct paths for a robot to travel from the top-left cell to the bottom-right cell of an empty rectangular grid.
 *
 * Input:
 * Positive integers m and n representing the grid's row and column counts.
 *
 * Expected output:
 * Return the number of different paths.
 *
 * Rules and constraints:
 * The robot may move only one cell right or one cell down at a time. The grid has no blocked cells.
 *
 * Example:
 * m = 3, n = 7
 * 28.
 *
 * Solution overview:
 * Use one-dimensional dynamic programming, accumulating ways from the cell above and the cell to the left. O(M*N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/unique-paths/
 */
public class UniquePaths_62 {
    public int uniquePaths(int m, int n) {
        if (m <= 0 || n <= 0)
            return 0;
        long[] dp = new long[n];
        java.util.Arrays.fill(dp, 1);
        for (int row = 1; row < m; row++)
            for (int col = 1; col < n; col++)
                dp[col] += dp[col - 1];
        return Math.toIntExact(dp[n - 1]);
    }

    public static void main(String[] args) {
        System.out.println(new UniquePaths_62().uniquePaths(3, 7));
        // 28
    }
}
