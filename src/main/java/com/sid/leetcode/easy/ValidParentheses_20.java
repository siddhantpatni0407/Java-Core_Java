package com.sid.leetcode.easy;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 20 - Valid Parentheses
 *
 * Problem definition:
 * Determine whether a string containing bracket characters is properly balanced and nested.
 *
 * Input:
 * A string s containing the bracket symbols (, ), [, ], { and }.
 *
 * Expected output:
 * Return true if the string is valid and false otherwise.
 *
 * Rules and constraints:
 * Every opening bracket must be closed by the same bracket type, and closing must follow last-opened-first-closed order. No closing bracket may appear without a matching opening bracket.
 *
 * Example:
 * s = "()[]{}"
 * true.
 *
 * Solution overview:
 * Use a stack of opening brackets and verify each closing bracket against the most recent opening one. O(N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/valid-parentheses/
 */
public class ValidParentheses_20 {
    public boolean isValid(String s) {
        if (s == null) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            switch (ch) {
                case '(', '[', '{' -> stack.push(ch);
                case ')' -> {
                    if (stack.isEmpty() || stack.pop() != '(')
                        return false;
                }
                case ']' -> {
                    if (stack.isEmpty() || stack.pop() != '[')
                        return false;
                }
                case '}' -> {
                    if (stack.isEmpty() || stack.pop() != '{')
                        return false;
                }
                default -> {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(new ValidParentheses_20().isValid("()[]{}"));
        // true
        System.out.println(new ValidParentheses_20().isValid("(]"));
        // false
    }
}
