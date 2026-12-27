package com.sid.leetcode.easy;

/**
 * LeetCode 14 - Longest Common Prefix.
 * Uses the first string as a candidate prefix and shortens it until
 * it matches the beginning of every other string.
 *
 * Time: O(S), where S is the total number of characters inspected.
 * Space: O(1) auxiliary space.
 */
public class LongestCommonPrefix_14 {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];
        for (int i = 1; i < strs.length && !prefix.isEmpty(); i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        System.out.println(new LongestCommonPrefix_14()
                .longestCommonPrefix(new String[]{"flower", "flow", "flight"})); // fl
    }
}
