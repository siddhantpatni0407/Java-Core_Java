package com.sid.leetcode.medium;

/** LeetCode 59 - Spiral Matrix II. Fills an n x n matrix clockwise in layers. */
public class SpiralMatrixII_59 {
    public int[][] generateMatrix(int n) {
        if (n < 0) throw new IllegalArgumentException("n cannot be negative");
        int[][] matrix = new int[n][n];
        int top=0, bottom=n-1, left=0, right=n-1, value=1;
        while (top<=bottom && left<=right) {
            for (int c=left;c<=right;c++) matrix[top][c]=value++;
            top++;
            for (int r=top;r<=bottom;r++) matrix[r][right]=value++;
            right--;
            if (top<=bottom) {
                for (int c=right;c>=left;c--) matrix[bottom][c]=value++;
                bottom--;
            }
            if (left<=right) {
                for (int r=bottom;r>=top;r--) matrix[r][left]=value++;
                left++;
            }
        }
        return matrix;
    }
    public static void main(String[] args) {
        for (int[] row : new SpiralMatrixII_59().generateMatrix(3)) System.out.println(java.util.Arrays.toString(row));
    }
}
