package com.sid.leetcode.hard;

/**
 * LeetCode 84 - Largest Rectangle in Histogram
 *
 * Problem definition:
 * Find the largest rectangular area that can be formed using consecutive bars in a histogram.
 *
 * Input:
 * An array heights where heights[i] is the non-negative height of a bar of width one.
 *
 * Expected output:
 * Return the maximum rectangle area.
 *
 * Rules and constraints:
 * The rectangle must span a contiguous range of bars and cannot exceed the minimum bar height in that range. The input may be empty.
 *
 * Example:
 * heights = [2, 1, 5, 6, 2, 3]
 * 10, using the bars of heights 5 and 6 with width two.
 *
 * Solution overview:
 * Use a monotonic increasing stack of indices and calculate areas when a lower bar ends a height range. O(N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/largest-rectangle-in-histogram/
 */
public class LargestRectangleInHistogram_84 {
    public int largestRectangleArea(int[] heights) {
        if (heights == null)
            return 0;
        int n = heights.length, max = 0;
        int[] stack = new int[n + 1];
        int top = -1;
        for (int i = 0; i <= n; i++) {
            int current = i == n ? 0 : heights[i];
            while (top >= 0 && heights[stack[top]] > current) {
                int height = heights[stack[top--]];
                int left = top < 0 ? 0 : stack[top] + 1;
                max = Math.max(max, height * (i - left));
            }
            stack[++top] = i;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(new LargestRectangleInHistogram_84().largestRectangleArea(new int[]{
            2,
            1,
            5,
            6,
            2,
            3
        }
        ));
        // 10
    }
}
