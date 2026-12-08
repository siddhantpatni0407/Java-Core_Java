package com.sid.hackerrank;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/** HackerRank: Balanced Brackets. O(N) time and O(N) space. */
public class BalancedBrackets {
    private static final Map<Character, Character> MATCHING = Map.of(
            ')', '(', ']', '[', '}', '{');

    public static boolean isBalanced(String expression) {
        if (expression == null) return false;
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : expression.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (MATCHING.containsKey(ch)) {
                if (stack.isEmpty() || stack.pop() != MATCHING.get(ch)) return false;
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("{[()]}")); // true
        System.out.println(isBalanced("{[(])}")); // false
    }
}
