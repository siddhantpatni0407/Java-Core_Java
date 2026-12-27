package com.sid.leetcode.medium;

/**
 * LeetCode 73 - Set Matrix Zeroes
 *
 * Problem definition:
 * Modify a matrix so that if any cell is zero, every cell in that cell's row and column becomes zero.
 *
 * Input:
 * An m by n integer matrix matrix.
 *
 * Expected output:
 * Update the matrix in place according to the zeroing rule.
 *
 * Rules and constraints:
 * All zeroing decisions must be based on the original matrix, not on zeros introduced during the transformation. The intended solution uses constant extra space.
 *
 * Example:
 * matrix = [[1,1,1],[1,0,1],[1,1,1]]
 * [[1,0,1],[0,0,0],[1,0,1]].
 *
 * Solution overview:
 * Use the first row and first column as markers, while separately remembering whether either originally contained zero. O(M*N) time and O(1) extra space.
 *
 * Problem link:
 * https://leetcode.com/problems/set-matrix-zeroes/
 */
public class SetMatrixZeroes_73 {
    public void setZeroes(int[][] matrix) {
        if (matrix == null || matrix.length == 0)
            return;
        int rows = matrix.length, cols = matrix[0].length;
        boolean firstRow = false, firstCol = false;
        for (int c = 0; c < cols; c++)
            if (matrix[0][c] == 0)
                firstRow = true;
        for (int r = 0; r < rows; r++)
            if (matrix[r][0] == 0)
                firstCol = true;
        for (int r = 1; r < rows; r++) {
            if (matrix[r] == null || matrix[r].length != cols)
                throw new IllegalArgumentException("Matrix must be rectangular");
            for (int c = 1; c < cols; c++)
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                matrix[0][c] = 0;
            }
        }
        for (int r = 1; r < rows; r++)
            for (int c = 1; c < cols; c++)
                if (matrix[r][0] == 0 || matrix[0][c] == 0)
                    matrix[r][c] = 0;
        if (firstRow)
            java.util.Arrays.fill(matrix[0], 0);
        if (firstCol)
            for (int r = 0; r < rows; r++)
                matrix[r][0] = 0;
    }

    public static void main(String[] args) {
        int[][] a = {
            {
                1,
                1,
                1
            },
            {
                1, 0, 1
            },
            {
                1, 1, 1
            }
        };
        new SetMatrixZeroes_73().setZeroes(a);
        for (int[] row : a)
            System.out.println(java.util.Arrays.toString(row));
    }
}
