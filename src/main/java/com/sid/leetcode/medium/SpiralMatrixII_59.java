package com.sid.leetcode.medium;

/**
 * LeetCode 59 - Spiral Matrix II
 *
 * Problem definition:
 * Create an n by n matrix filled with consecutive integers from 1 through n squared in clockwise spiral order.
 *
 * Input:
 * A positive integer n representing the matrix dimension.
 *
 * Expected output:
 * Return the generated n by n matrix.
 *
 * Rules and constraints:
 * Begin in the top-left corner and continue clockwise around successive inner layers until every cell is filled.
 *
 * Example:
 * n = 3
 * [[1,2,3],[8,9,4],[7,6,5]].
 *
 * Solution overview:
 * Fill the top, right, bottom and left boundaries while shrinking the unfilled region. O(N squared) time and O(1) auxiliary space excluding the output matrix.
 *
 * Problem link:
 * https://leetcode.com/problems/spiral-matrix-ii/
 */
public class SpiralMatrixII_59 {
    public int[][] generateMatrix(int n) {
        if (n < 0)
            throw new IllegalArgumentException("n cannot be negative");
        int[][] matrix = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1, value = 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++)
                matrix[top][c] = value++;
            top++;
            for (int r = top; r <= bottom; r++)
                matrix[r][right] = value++;
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--)
                    matrix[bottom][c] = value++;
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--)
                    matrix[r][left] = value++;
                left++;
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        for (int[] row : new SpiralMatrixII_59().generateMatrix(3))
            System.out.println(java.util.Arrays.toString(row));
    }
}
