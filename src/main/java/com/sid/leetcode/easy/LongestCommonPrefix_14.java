package com.sid.leetcode.easy;

/**
 * LeetCode 14 - Longest Common Prefix
 *
 * Problem definition:
 * Find the longest prefix that is shared by every string in an array.
 *
 * Input:
 * An array of strings strs.
 *
 * Expected output:
 * Return the longest common prefix, or an empty string when no common prefix exists.
 *
 * Rules and constraints:
 * A prefix must begin at index zero in each string. An empty input array has no common prefix.
 *
 * Example:
 * strs = ["flower", "flow", "flight"]
 * "fl".
 *
 * Solution overview:
 * Start with one string as a candidate prefix and shorten it until every string starts with it. O(S) total character work in the worst case.
 *
 * Problem link:
 * https://leetcode.com/problems/longest-common-prefix/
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
        System.out.println(new LongestCommonPrefix_14().longestCommonPrefix(new String[]{
            "flower",
            "flow",
            "flight"
        }
        ));
        // fl
    }
}
