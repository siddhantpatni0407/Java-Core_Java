package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 54 - Spiral Matrix
 *
 * Problem definition:
 * Return the elements of a matrix in clockwise spiral order, starting at its top-left corner.
 *
 * Input:
 * An m by n integer matrix.
 *
 * Expected output:
 * Return a list containing each matrix element once in clockwise spiral order.
 *
 * Rules and constraints:
 * The matrix may be rectangular, including a single row or single column. Do not visit an element more than once.
 *
 * Example:
 * matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * [1, 2, 3, 6, 9, 8, 7, 4, 5].
 *
 * Solution overview:
 * Maintain shrinking top, bottom, left and right boundaries and traverse each exposed edge. O(M*N) time and O(1) auxiliary space excluding output.
 *
 * Problem link:
 * https://leetcode.com/problems/spiral-matrix/
 */
public class SpiralMatrix_54 {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return result;
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++)
                result.add(matrix[top][c]);
            top++;
            for (int r = top; r <= bottom; r++)
                result.add(matrix[r][right]);
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--)
                    result.add(matrix[bottom][c]);
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--)
                    result.add(matrix[r][left]);
                left++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(new SpiralMatrix_54().spiralOrder(new int[][]{
            {
                1,
                2,
                3
            },
            {
                4, 5, 6
            },
            {
                7, 8, 9
            }
        }
        ));
    }
}
