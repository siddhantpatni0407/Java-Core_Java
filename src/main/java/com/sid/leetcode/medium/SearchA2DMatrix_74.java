package com.sid.leetcode.medium;

/**
 * LeetCode 74 - Search a 2D Matrix
 *
 * Problem definition:
 * Search for a target in a matrix whose rows are sorted and whose first element in each row is greater than the last element of the preceding row.
 *
 * Input:
 * An m by n matrix and an integer target.
 *
 * Expected output:
 * Return true if the target is present and false otherwise.
 *
 * Rules and constraints:
 * Rows are sorted from left to right and the complete matrix can be viewed as one sorted sequence in row-major order.
 *
 * Example:
 * matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
 * true.
 *
 * Solution overview:
 * Apply binary search to the flattened row-major index range and map each index back to row and column. O(log(M*N)) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/search-a-2d-matrix/
 */
public class SearchA2DMatrix_74 {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return false;
        int rows = matrix.length, cols = matrix[0].length;
        for (int[] row : matrix)
            if (row == null || row.length != cols)
                throw new IllegalArgumentException("Matrix must be rectangular");
        int left = 0, right = rows * cols - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int value = matrix[mid / cols][mid % cols];
            if (value == target)
                return true;
            if (value < target)
                left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(new SearchA2DMatrix_74().searchMatrix(new int[][]{
            {
                1,
                3,
                5,
                7
            },
            {
                10, 11, 16, 20
            },
            {
                23, 30, 34, 60
            }
        }, 3));
    }
}
