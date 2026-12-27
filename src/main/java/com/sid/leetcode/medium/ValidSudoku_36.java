package com.sid.leetcode.medium;

/**
 * LeetCode 36 - Valid Sudoku
 *
 * Problem definition:
 * Determine whether a partially completed 9 by 9 Sudoku board follows Sudoku placement rules.
 *
 * Input:
 * A 9 by 9 character board containing digits '1' through '9' or '.' for empty cells.
 *
 * Expected output:
 * Return true when the current filled cells do not violate Sudoku rules; otherwise return false.
 *
 * Rules and constraints:
 * Each row, column and 3 by 3 sub-box may contain each digit at most once. Empty cells impose no restriction; the board need not already be solvable.
 *
 * Example:
 * A partially filled board with no repeated digit in any row, column or sub-box.
 * true for a board that satisfies all three uniqueness rules.
 *
 * Solution overview:
 * Track which digits have appeared in every row, column and sub-box while scanning once. O(1) time and space for the fixed 9 by 9 board.
 *
 * Problem link:
 * https://leetcode.com/problems/valid-sudoku/
 */
public class ValidSudoku_36 {
    public boolean isValidSudoku(char[][] board) {
        if (board == null || board.length != 9) {
            return false;
        }
        boolean[][] rows = new boolean[9][10];
        boolean[][] columns = new boolean[9][10];
        boolean[][] boxes = new boolean[9][10];
        for (int row = 0; row < 9; row++) {
            if (board[row] == null || board[row].length != 9) {
                return false;
            }
            for (int col = 0; col < 9; col++) {
                char ch = board[row][col];
                if (ch == '.')
                    continue;
                if (ch < '1' || ch > '9')
                    return false;
                int digit = ch - '0';
                int box = (row / 3) * 3 + col / 3;
                if (rows[row][digit] || columns[col][digit] || boxes[box][digit]) {
                    return false;
                }
                rows[row][digit] = true;
                columns[col][digit] = true;
                boxes[box][digit] = true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
            {
                '5',
                '3',
                '.',
                '.',
                '7',
                '.',
                '.',
                '.',
                '.'
            },
            {
                '6', '.', '.', '1', '9', '5', '.', '.', '.'
            },
            {
                '.', '9', '8', '.', '.', '.', '.', '6', '.'
            },
            {
                '8', '.', '.', '.', '6', '.', '.', '.', '3'
            },
            {
                '4', '.', '.', '8', '.', '3', '.', '.', '1'
            },
            {
                '7', '.', '.', '.', '2', '.', '.', '.', '6'
            },
            {
                '.', '6', '.', '.', '.', '.', '2', '8', '.'
            },
            {
                '.', '.', '.', '4', '1', '9', '.', '.', '5'
            },
            {
                '.', '.', '.', '.', '8', '.', '.', '7', '9'
            }
        };
        System.out.println(new ValidSudoku_36().isValidSudoku(board));
        // true
    }
}
