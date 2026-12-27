package com.sid.leetcode.hard;

/**
 * LeetCode 52 - N-Queens II
 *
 * Problem definition:
 * Count how many distinct ways n queens can be placed on an n by n board without any queen attacking another.
 *
 * Input:
 * A positive integer n representing the board dimensions and number of queens.
 *
 * Expected output:
 * Return the total number of valid board arrangements.
 *
 * Rules and constraints:
 * No two queens may share a row, column or diagonal. This problem asks only for the count, not the actual board arrangements.
 *
 * Example:
 * n = 4
 * 2.
 *
 * Solution overview:
 * Use backtracking with occupied-column and diagonal markers, accumulating one count whenever all rows have a queen. Exponential search with O(n) auxiliary state.
 *
 * Problem link:
 * https://leetcode.com/problems/n-queens-ii/
 */
public class NQueensII_52 {
    public int totalNQueens(int n) {
        if (n <= 0)
            return 0;
        return count(0, n, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1]);
    }

    private int count(int row, int n, boolean[] cols, boolean[] diag1, boolean[] diag2) {
        if (row == n)
            return 1;
        int total = 0;
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1, d2 = row + col;
            if (cols[col] || diag1[d1] || diag2[d2])
                continue;
            cols[col] = diag1[d1] = diag2[d2] = true;
            total += count(row + 1, n, cols, diag1, diag2);
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(new NQueensII_52().totalNQueens(4));
        // 2
    }
}
