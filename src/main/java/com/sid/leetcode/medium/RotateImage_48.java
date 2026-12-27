package com.sid.leetcode.medium;

/**
 * LeetCode 48 - Rotate Image.
 * Rotates an N x N matrix clockwise in-place by transposing it and
 * reversing each row.
 *
 * Time: O(N^2), Space: O(1).
 */
public class RotateImage_48 {

    public void rotate(int[][] matrix) {
        if (matrix == null) throw new IllegalArgumentException("Matrix must not be null");
        int n = matrix.length;
        for (int[] row : matrix) {
            if (row == null || row.length != n) {
                throw new IllegalArgumentException("Matrix must be square");
            }
        }

        // Transpose across the main diagonal.
        for (int row = 0; row < n; row++) {
            for (int col = row + 1; col < n; col++) {
                int temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        }

        // Reverse each transposed row to complete a clockwise rotation.
        for (int[] row : matrix) {
            for (int left = 0, right = n - 1; left < right; left++, right--) {
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        new RotateImage_48().rotate(matrix);
        for (int[] row : matrix) System.out.println(java.util.Arrays.toString(row));
    }
}
