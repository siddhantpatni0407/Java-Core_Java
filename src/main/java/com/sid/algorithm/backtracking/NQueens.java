package com.sid.algorithm.backtracking;

import java.util.ArrayList;
import java.util.List;

/** Generate all N-Queens board arrangements using backtracking. */
public class NQueens {
    public static List<List<String>> solve(int n) {
        if (n < 1) throw new IllegalArgumentException("n must be positive");
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) java.util.Arrays.fill(row, '.');
        placeQueen(0, board, solutions);
        return solutions;
    }

    private static void placeQueen(int row, char[][] board, List<List<String>> solutions) {
        int n = board.length;
        if (row == n) {
            List<String> solution = new ArrayList<>();
            for (char[] line : board) solution.add(new String(line));
            solutions.add(solution);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (!isSafe(row, col, board)) continue;
            board[row][col] = 'Q';
            placeQueen(row + 1, board, solutions);
            board[row][col] = '.';
        }
    }

    private static boolean isSafe(int row, int col, char[][] board) {
        for (int previous = 0; previous < row; previous++) {
            if (board[previous][col] == 'Q') return false;
            int distance = row - previous;
            if (col - distance >= 0 && board[previous][col - distance] == 'Q') return false;
            if (col + distance < board.length && board[previous][col + distance] == 'Q') return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("4-Queens solutions: " + solve(4).size()); // 2
    }
}
