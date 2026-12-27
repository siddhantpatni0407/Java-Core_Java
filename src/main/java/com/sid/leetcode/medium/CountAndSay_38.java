package com.sid.leetcode.medium;

/**
 * LeetCode 38 - Count and Say
 *
 * Problem definition:
 * Generate the nth term of a sequence where each term describes the consecutive digit runs in the previous term.
 *
 * Input:
 * A positive integer n specifying which sequence term to produce.
 *
 * Expected output:
 * Return the nth count-and-say string.
 *
 * Rules and constraints:
 * The first term is "1". Each next term describes each maximal run by writing its run length followed by the repeated digit.
 *
 * Example:
 * n = 5
 * "111221".
 *
 * Solution overview:
 * Build each next string by scanning runs in the previous term. Time is proportional to the total characters generated; extra space is proportional to the next term.
 *
 * Problem link:
 * https://leetcode.com/problems/count-and-say/
 */
public class CountAndSay_38 {
    public String countAndSay(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }
        String current = "1";
        for (int term = 2; term <= n; term++) {
            StringBuilder next = new StringBuilder();
            int index = 0;
            while (index < current.length()) {
                char digit = current.charAt(index);
                int end = index;
                while (end < current.length() && current.charAt(end) == digit) {
                    end++;
                }
                next.append(end - index).append(digit);
                index = end;
            }
            current = next.toString();
        }
        return current;
    }

    public static void main(String[] args) {
        System.out.println(new CountAndSay_38().countAndSay(5));
        // 111221
    }
}
