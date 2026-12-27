package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 22 - Generate Parentheses.
 * Backtracking adds '(' while fewer than n are used and ')' only when
 * doing so cannot create an invalid prefix.
 *
 * Time: O(Cn * n), where Cn is the nth Catalan number.
 * Space: O(n) auxiliary recursion space, excluding results.
 */
public class GenerateParentheses_22 {

    public List<String> generateParenthesis(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n cannot be negative");
        }
        List<String> result = new ArrayList<>();
        backtrack(n, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(int n, int open, int close,
                           StringBuilder current, List<String> result) {
        if (current.length() == 2 * n) {
            result.add(current.toString());
            return;
        }

        if (open < n) {
            current.append('(');
            backtrack(n, open + 1, close, current, result);
            current.deleteCharAt(current.length() - 1);
        }
        if (close < open) {
            current.append(')');
            backtrack(n, open, close + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new GenerateParentheses_22().generateParenthesis(3));
    }
}
