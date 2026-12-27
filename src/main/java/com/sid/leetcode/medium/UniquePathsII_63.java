package com.sid.leetcode.medium;

/**
 * LeetCode 63 - Unique Paths II
 *
 * Problem definition:
 * Count paths through a rectangular grid from its top-left to bottom-right cell when some cells contain obstacles.
 *
 * Input:
 * An m by n grid where 1 marks an obstacle and 0 marks an open cell.
 *
 * Expected output:
 * Return the number of paths that reach the destination.
 *
 * Rules and constraints:
 * The robot may move only right or down. A path cannot enter an obstacle. An obstacle at the start or destination makes the path count zero.
 *
 * Example:
 * obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
 * 2.
 *
 * Solution overview:
 * Use one-dimensional dynamic programming and reset the path count to zero whenever an obstacle is encountered. O(M*N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/unique-paths-ii/
 */
public class UniquePathsII_63 {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if (obstacleGrid == null || obstacleGrid.length == 0 || obstacleGrid[0].length == 0)
            return 0;
        int rows = obstacleGrid.length, cols = obstacleGrid[0].length;
        long[] dp = new long[cols];
        dp[0] = obstacleGrid[0][0] == 1 ? 0 : 1;
        for (int r = 0; r < rows; r++) {
            if (obstacleGrid[r] == null || obstacleGrid[r].length != cols)
                throw new IllegalArgumentException("Grid must be rectangular");
            for (int c = 0; c < cols; c++) {
                if (obstacleGrid[r][c] == 1)
                    dp[c] = 0;
                else if (c > 0)
                    dp[c] += dp[c - 1];
            }
        }
        return Math.toIntExact(dp[cols - 1]);
    }

    public static void main(String[] args) {
        System.out.println(new UniquePathsII_63().uniquePathsWithObstacles(new int[][]{
            {
                0,
                0,
                0
            },
            {
                0, 1, 0
            },
            {
                0, 0, 0
            }
        }
        ));
        // 2
    }
}
