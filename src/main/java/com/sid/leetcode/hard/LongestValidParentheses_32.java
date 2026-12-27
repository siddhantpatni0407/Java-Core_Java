package com.sid.leetcode.hard;

/**
 * LeetCode 32 - Longest Valid Parentheses.
 * Uses indices as stack entries. The base index is reset after an unmatched
 * closing parenthesis; valid lengths are measured from the last invalid index.
 *
 * Time: O(N), Space: O(N).
 */
public class LongestValidParentheses_32 {

    public int longestValidParentheses(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int[] stack = new int[s.length() + 1];
        int top = -1;
        stack[++top] = -1;
        int maximum = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack[++top] = i;
            } else {
                top--; // Match the most recent opening bracket, if one exists.
                if (top < 0) {
                    stack[++top] = i; // New boundary after an unmatched ')'.
                } else {
                    maximum = Math.max(maximum, i - stack[top]);
                }
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println(new LongestValidParentheses_32().longestValidParentheses(")()())")); // 4
    }
}
