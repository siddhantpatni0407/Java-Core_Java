package com.sid.leetcode.medium;

/**
 * LeetCode 6 - Zigzag Conversion
 *
 * Problem definition:
 * Arrange the characters of a string in a zigzag pattern across a specified number of rows, alternating between downward and upward diagonal movement, then read each row from top to bottom.
 *
 * Input:
 * A string s and positive integer numRows.
 *
 * Expected output:
 * Return the string formed by concatenating the zigzag rows.
 *
 * Rules and constraints:
 * If there is one row, or the row count is at least the string length, the original string is returned.
 *
 * Example:
 * s = "PAYPALISHIRING", numRows = 3
 * "PAHNAPLSIIGYIR".
 *
 * Solution overview:
 * Simulate row traversal using a direction flag and one StringBuilder per row. O(N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/zigzag-conversion/
 */
public class ZigzagConversion_6 {
    public String convert(String s, int numRows) {
        if (s == null || numRows <= 0) {
            throw new IllegalArgumentException("String must not be null and rows must be positive");
        }
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }
        StringBuilder[] rows = new StringBuilder[Math.min(numRows, s.length())];
        for (int i = 0; i < rows.length; i++) {
            rows[i] = new StringBuilder();
        }
        int currentRow = 0;
        int direction = 1;
        for (char ch : s.toCharArray()) {
            rows[currentRow].append(ch);
            if (currentRow == 0) {
                direction = 1;
            } else if (currentRow == numRows - 1) {
                direction = -1;
            }
            currentRow += direction;
        }
        StringBuilder result = new StringBuilder(s.length());
        for (StringBuilder row : rows) {
            result.append(row);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        ZigzagConversion_6 solution = new ZigzagConversion_6();
        System.out.println(solution.convert("PAYPALISHIRING", 3));
        // PAHNAPLSIIGYIR
    }
}
