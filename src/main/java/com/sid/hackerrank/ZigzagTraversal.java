package com.sid.hackerrank;

import java.util.ArrayList;
import java.util.List;

/**
 * Traverses a rectangular matrix diagonally in alternating zigzag directions.
 */
public class ZigzagTraversal {

    public static List<Integer> diagonalOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) {
            return result;
        }
        int columns = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("Matrix must be rectangular");
            }
        }
        if (columns == 0) {
            return result;
        }

        int rows = matrix.length;
        for (int diagonal = 0; diagonal < rows + columns - 1; diagonal++) {
            int rowStart = Math.max(0, diagonal - columns + 1);
            int rowEnd = Math.min(rows - 1, diagonal);
            if (diagonal % 2 == 0) {
                for (int row = rowEnd; row >= rowStart; row--) {
                    result.add(matrix[row][diagonal - row]);
                }
            } else {
                for (int row = rowStart; row <= rowEnd; row++) {
                    result.add(matrix[row][diagonal - row]);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println(diagonalOrder(matrix));
    }
}
