package com.sid.leetcode.hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 51 - N-Queens
 *
 * Problem definition:
 * Place n queens on an n by n chessboard so that no two queens attack each other.
 *
 * Input:
 * A positive integer n representing both the number of rows and columns.
 *
 * Expected output:
 * Return every distinct valid board arrangement, represented as a list of strings.
 *
 * Rules and constraints:
 * Each row must contain exactly one queen. No two queens may share a column, row or diagonal. Empty squares are represented by '.', and queens by 'Q'.
 *
 * Example:
 * n = 4
 * Two valid board arrangements are returned.
 *
 * Solution overview:
 * Backtrack row by row while tracking occupied columns and diagonals. The search is exponential in n and the result itself may be large.
 *
 * Problem link:
 * https://leetcode.com/problems/n-queens/
 */
public class NQueens_51 {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        if (n <= 0)
            return result;
        char[][] board = new char[n][n];
        for (char[] row : board)
            Arrays.fill(row, '.');
        backtrack(0, board, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1], result);
        return result;
    }

    private void backtrack(int row, char[][] board, boolean[] cols, boolean[] diag1, boolean[] diag2, List<List<String>> result) {
        int n = board.length;
        if (row == n) {
            List<String> solution = new ArrayList<>();
            for (char[] line : board)
                solution.add(new String(line));
            result.add(solution);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1, d2 = row + col;
            if (cols[col] || diag1[d1] || diag2[d2])
                continue;
            board[row][col] = 'Q';
            cols[col] = diag1[d1] = diag2[d2] = true;
            backtrack(row + 1, board, cols, diag1, diag2, result);
            board[row][col] = '.';
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(new NQueens_51().solveNQueens(4));
    }
}
