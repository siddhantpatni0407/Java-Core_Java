package com.sid.leetcode.medium;

/**
 * LeetCode 64 - Minimum Path Sum
 *
 * Problem definition:
 * Find a path from the top-left to the bottom-right of a grid that has the smallest possible sum of visited cell values.
 *
 * Input:
 * A rows by columns grid of non-negative integers.
 *
 * Expected output:
 * Return the minimum path sum.
 *
 * Rules and constraints:
 * Movement is restricted to right or down. Include both the starting cell and destination cell in the sum.
 *
 * Example:
 * grid = [[1,3,1],[1,5,1],[4,2,1]]
 * 7, from path 1 -> 3 -> 1 -> 1 -> 1.
 *
 * Solution overview:
 * Use dynamic programming to store the cheapest cost to reach each column while scanning rows. O(M*N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/minimum-path-sum/
 */
public class MinimumPathSum_64 {
    public int minPathSum(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0)
            return 0;
        int rows = grid.length, cols = grid[0].length;
        long[] dp = new long[cols];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int r = 0; r < rows; r++) {
            if (grid[r] == null || grid[r].length != cols)
                throw new IllegalArgumentException("Grid must be rectangular");
            for (int c = 0; c < cols; c++) {
                if (c > 0)
                    dp[c] = Math.min(dp[c], dp[c - 1]);
                dp[c] += grid[r][c];
            }
        }
        return Math.toIntExact(dp[cols - 1]);
    }

    public static void main(String[] args) {
        System.out.println(new MinimumPathSum_64().minPathSum(new int[][]{
            {
                1,
                3,
                1
            },
            {
                1, 5, 1
            },
            {
                4, 2, 1
            }
        }
        ));
        // 7
    }
}
