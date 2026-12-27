package com.sid.leetcode.hard;

/**
 * LeetCode 32 - Longest Valid Parentheses
 *
 * Problem definition:
 * Find the length of the longest contiguous substring that forms a valid sequence of opening and closing parentheses.
 *
 * Input:
 * A string s containing only '(' and ')' characters.
 *
 * Expected output:
 * Return the length of the longest valid parentheses substring.
 *
 * Rules and constraints:
 * A valid sequence is correctly nested and fully balanced. The answer is zero if no non-empty valid substring exists.
 *
 * Example:
 * s = ")()())"
 * 4, for the substring "()()".
 *
 * Solution overview:
 * Use a stack of indices or dynamic programming to track valid suffix lengths. O(N) time and O(N) space for the stack approach.
 *
 * Problem link:
 * https://leetcode.com/problems/longest-valid-parentheses/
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
                top--;
                // Match the most recent opening bracket, if one exists.
                if (top < 0) {
                    stack[++top] = i;
                    // New boundary after an unmatched ')'.
                } else {
                    maximum = Math.max(maximum, i - stack[top]);
                }
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println(new LongestValidParentheses_32().longestValidParentheses(")()())"));
        // 4
    }
}
