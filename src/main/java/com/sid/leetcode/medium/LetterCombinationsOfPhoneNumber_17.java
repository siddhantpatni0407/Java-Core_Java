package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 17 - Letter Combinations of a Phone Number
 *
 * Problem definition:
 * Generate every possible letter string represented by a sequence of phone keypad digits.
 *
 * Input:
 * A string digits containing digits from 2 through 9.
 *
 * Expected output:
 * Return all possible letter combinations in any order.
 *
 * Rules and constraints:
 * Each digit maps to its traditional telephone keypad letters. An empty input produces an empty result.
 *
 * Example:
 * digits = "23"
 * ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"].
 *
 * Solution overview:
 * Use backtracking to choose one mapped letter for each digit. O(4^N * N) upper-bound time, with O(N) recursion depth plus result storage.
 *
 * Problem link:
 * https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 */
public class LetterCombinationsOfPhoneNumber_17 {
    private static final String[] LETTERS = {
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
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
