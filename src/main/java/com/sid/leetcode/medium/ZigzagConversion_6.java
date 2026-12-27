package com.sid.leetcode.medium;

/**
 * LeetCode 6 - Zigzag Conversion.
 * Writes the characters row by row while changing direction at the first
 * and last rows, then joins the rows.
 *
 * Time: O(N), Space: O(N).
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
        System.out.println(solution.convert("PAYPALISHIRING", 3)); // PAHNAPLSIIGYIR
    }
}
