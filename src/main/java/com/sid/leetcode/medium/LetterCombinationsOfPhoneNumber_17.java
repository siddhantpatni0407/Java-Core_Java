package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 17 - Letter Combinations of a Phone Number.
 * Backtracking appends one valid letter for each digit and explores
 * all combinations before restoring the StringBuilder to its prior state.
 *
 * Time: O(4^N * N) upper bound, Space: O(N) recursion/output-building space.
 */
public class LetterCombinationsOfPhoneNumber_17 {

    private static final String[] LETTERS = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }
        for (char digit : digits.toCharArray()) {
            if (digit < '2' || digit > '9') {
                throw new IllegalArgumentException("Digits must be between 2 and 9");
            }
        }
        backtrack(digits, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String digits, int index, StringBuilder current, List<String> result) {
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        String choices = LETTERS[digits.charAt(index) - '0'];
        for (int i = 0; i < choices.length(); i++) {
            current.append(choices.charAt(i));
            backtrack(digits, index + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new LetterCombinationsOfPhoneNumber_17().letterCombinations("23"));
    }
}
