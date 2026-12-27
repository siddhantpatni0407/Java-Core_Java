package com.sid.leetcode.hard;

/**
 * LeetCode 37 - Sudoku Solver.
 * Backtracking tries each legal digit in an empty cell. Row, column and
 * box lookup tables make each candidate check constant time.
 *
 * Time: O(9^E) worst case, where E is the number of empty cells.
 * Space: O(E) recursion depth plus O(1) lookup tables for a 9x9 board.
 */
public class SudokuSolver_37 {

    private final boolean[][] rows = new boolean[9][10];
    private final boolean[][] columns = new boolean[9][10];
    private final boolean[][] boxes = new boolean[9][10];

    public void solveSudoku(char[][] board) {
        if (board == null || board.length != 9) {
            throw new IllegalArgumentException("Board must be 9x9");
        }

        // Reset state so the same solver instance can be reused.
        for (int i = 0; i < 9; i++) {
            java.util.Arrays.fill(rows[i], false);
            java.util.Arrays.fill(columns[i], false);
            java.util.Arrays.fill(boxes[i], false);
        }

        for (int r = 0; r < 9; r++) {
            if (board[r] == null || board[r].length != 9) {
                throw new IllegalArgumentException("Board must be 9x9");
            }
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') continue;
                if (ch < '1' || ch > '9') {
                    throw new IllegalArgumentException("Invalid board character");
                }

                int digit = ch - '0';
                int box = boxIndex(r, c);
                if (rows[r][digit] || columns[c][digit] || boxes[box][digit]) {
                    throw new IllegalArgumentException("Initial board contains duplicate digits");
                }
                rows[r][digit] = columns[c][digit] = boxes[box][digit] = true;
            }
        }

        if (!backtrack(board, 0, 0)) {
            throw new IllegalArgumentException("The board has no valid solution");
        }
    }

    private boolean backtrack(char[][] board, int row, int col) {
        if (row == 9) return true;
        if (col == 9) return backtrack(board, row + 1, 0);
        if (board[row][col] != '.') return backtrack(board, row, col + 1);

        int box = boxIndex(row, col);
        for (int digit = 1; digit <= 9; digit++) {
            if (rows[row][digit] || columns[col][digit] || boxes[box][digit]) continue;

            board[row][col] = (char) ('0' + digit);
            rows[row][digit] = columns[col][digit] = boxes[box][digit] = true;

            if (backtrack(board, row, col + 1)) return true;

            // Undo the choice before trying the next digit.
            board[row][col] = '.';
            rows[row][digit] = columns[col][digit] = boxes[box][digit] = false;
        }
        return false;
    }

    private int boxIndex(int row, int col) {
        return (row / 3) * 3 + col / 3;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };
        new SudokuSolver_37().solveSudoku(board);
        for (char[] row : board) System.out.println(java.util.Arrays.toString(row));
    }
}
