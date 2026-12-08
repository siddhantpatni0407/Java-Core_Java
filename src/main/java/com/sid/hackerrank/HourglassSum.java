package com.sid.hackerrank;

/**
 * HackerRank: 2D Array - DS.
 * Finds the maximum hourglass sum in a 6x6 matrix.
 *
 * Time Complexity: O(1) for a fixed 6x6 matrix.
 * Space Complexity: O(1).
 */
public class HourglassSum {

    public static int maxHourglassSum(int[][] matrix) {
        if (matrix == null || matrix.length != 6) {
            throw new IllegalArgumentException("Matrix must have exactly 6 rows");
        }
        for (int[] row : matrix) {
            if (row == null || row.length != 6) {
                throw new IllegalArgumentException("Every matrix row must have 6 columns");
            }
        }

        int maximum = Integer.MIN_VALUE;
        for (int row = 0; row <= 3; row++) {
            for (int col = 0; col <= 3; col++) {
                int sum = matrix[row][col] + matrix[row][col + 1] + matrix[row][col + 2]
                        + matrix[row + 1][col + 1]
                        + matrix[row + 2][col] + matrix[row + 2][col + 1]
                        + matrix[row + 2][col + 2];
                maximum = Math.max(maximum, sum);
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 1, 1, 0, 0, 0},
                {0, 1, 0, 0, 0, 0},
                {1, 1, 1, 0, 0, 0},
                {0, 0, 2, 4, 4, 0},
                {0, 0, 0, 2, 0, 0},
                {0, 0, 1, 2, 4, 0}
        };
        System.out.println("Maximum hourglass sum: " + maxHourglassSum(matrix));
    }
}
