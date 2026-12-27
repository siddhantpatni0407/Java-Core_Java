package com.sid.leetcode.hard;

/** LeetCode 52 - N-Queens II. Counts valid boards using backtracking. */
public class NQueensII_52 {
    public int totalNQueens(int n) {
        if (n <= 0) return 0;
        return count(0, n, new boolean[n], new boolean[2*n-1], new boolean[2*n-1]);
    }
    private int count(int row, int n, boolean[] cols, boolean[] diag1, boolean[] diag2) {
        if (row == n) return 1;
        int total = 0;
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1, d2 = row + col;
            if (cols[col] || diag1[d1] || diag2[d2]) continue;
            cols[col] = diag1[d1] = diag2[d2] = true;
            total += count(row + 1, n, cols, diag1, diag2);
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
        return total;
    }
    public static void main(String[] args) {
        System.out.println(new NQueensII_52().totalNQueens(4)); // 2
    }
}
