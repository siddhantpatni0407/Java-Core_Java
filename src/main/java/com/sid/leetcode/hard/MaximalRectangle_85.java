package com.sid.leetcode.hard;

/**
 * LeetCode 85 - Maximal Rectangle
 *
 * Problem definition:
 * Find the largest rectangle containing only '1' characters in a binary matrix.
 *
 * Input:
 * A matrix of characters '0' and '1'.
 *
 * Expected output:
 * Return the area of the largest all-ones rectangle.
 *
 * Rules and constraints:
 * The rectangle must be contiguous and aligned with matrix rows and columns. An empty matrix has area zero.
 *
 * Example:
 * matrix = [[1,0,1,0,0],[1,0,1,1,1],[1,1,1,1,1],[1,0,0,1,0]]
 * 6.
 *
 * Solution overview:
 * Treat each row as the base of a histogram of consecutive ones and solve the largest-histogram-rectangle problem for each row. O(R*C) time and O(C) space.
 *
 * Problem link:
 * https://leetcode.com/problems/maximal-rectangle/
 */
public class MaximalRectangle_85 {
    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return 0;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int max = 0;
        for (char[] row : matrix) {
            if (row == null || row.length != cols)
                throw new IllegalArgumentException("Matrix must be rectangular");
            for (int c = 0; c < cols; c++)
                heights[c] = row[c] == '1' ? heights[c] + 1 : 0;
            max = Math.max(max, largestHistogram(heights));
        }
        return max;
    }

    private int largestHistogram(int[] heights) {
        int[] stack = new int[heights.length + 1];
        int top = -1, max = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];
            while (top >= 0 && heights[stack[top]] > current) {
                int height = heights[stack[top--]], left = top < 0 ? 0 : stack[top] + 1;
                max = Math.max(max, height * (i - left));
            }
            stack[++top] = i;
        }
        return max;
    }

    public static void main(String[] args) {
        char[][] m = {
            {
                '1',
                '0',
                '1',
                '0',
                '0'
            },
            {
                '1', '0', '1', '1', '1'
            },
            {
                '1', '1', '1', '1', '1'
            },
            {
                '1', '0', '0', '1', '0'
            }
        };
        System.out.println(new MaximalRectangle_85().maximalRectangle(m));
        // 6
    }
}
