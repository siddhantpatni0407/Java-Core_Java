package com.sid.leetcode.medium;

/**
 * LeetCode 38 - Count and Say.
 * Builds each term by reading consecutive runs in the previous term.
 *
 * Time: O(L) per generated term, where L is the prior term's length.
 * Space: O(L) for the next term.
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
        System.out.println(new CountAndSay_38().countAndSay(5)); // 111221
    }
}
