package com.sid.leetcode.easy;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 20 - Valid Parentheses.
 * A stack stores opening brackets; each closing bracket must match
 * the most recently opened bracket.
 *
 * Time: O(N), Space: O(N).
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
                    if (stack.isEmpty() || stack.pop() != '(') return false;
                }
                case ']' -> {
                    if (stack.isEmpty() || stack.pop() != '[') return false;
                }
                case '}' -> {
                    if (stack.isEmpty() || stack.pop() != '{') return false;
                }
                default -> {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(new ValidParentheses_20().isValid("()[]{}")); // true
        System.out.println(new ValidParentheses_20().isValid("(]")); // false
    }
}
