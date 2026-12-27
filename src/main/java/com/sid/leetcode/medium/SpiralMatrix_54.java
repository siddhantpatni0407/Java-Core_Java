package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.List;

/** LeetCode 54 - Spiral Matrix. Traverses shrinking top, bottom, left and right boundaries. */
public class SpiralMatrix_54 {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return result;
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) result.add(matrix[top][c]);
            top++;
            for (int r = top; r <= bottom; r++) result.add(matrix[r][right]);
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) result.add(matrix[bottom][c]);
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) result.add(matrix[r][left]);
                left++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(new SpiralMatrix_54().spiralOrder(new int[][]{{1,2,3},{4,5,6},{7,8,9}}));
    }
}
