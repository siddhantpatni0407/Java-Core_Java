package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 22 - Generate Parentheses
 *
 * Problem definition:
 * Generate every distinct string containing n pairs of parentheses that forms a valid balanced expression.
 *
 * Input:
 * An integer n representing the number of parenthesis pairs.
 *
 * Expected output:
 * Return all valid combinations in any order.
 *
 * Rules and constraints:
 * Every opening parenthesis must be matched by a closing parenthesis, and no prefix may contain more closing than opening parentheses. For n = 0, the empty string is the only combination.
 *
 * Example:
 * n = 3
 * ["((()))", "(()())", "(())()", "()(())", "()()()"].
 *
 * Solution overview:
 * Backtrack by adding an opening parenthesis while fewer than n are used, and a closing one only when it keeps the prefix valid. Output-sensitive Catalan growth.
 *
 * Problem link:
 * https://leetcode.com/problems/generate-parentheses/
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

    private void backtrack(int n, int open, int close, StringBuilder current, List<String> result) {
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
