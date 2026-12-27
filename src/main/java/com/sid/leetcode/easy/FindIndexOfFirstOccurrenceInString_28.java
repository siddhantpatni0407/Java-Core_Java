package com.sid.leetcode.easy;

/**
 * LeetCode 28 - Find the Index of the First Occurrence in a String.
 * Uses a straightforward substring scan.
 *
 * Time: O((N - M + 1) * M) worst case, Space: O(1) auxiliary.
 */
public class FindIndexOfFirstOccurrenceInString_28 {

    public int strStr(String haystack, String needle) {
        if (haystack == null || needle == null) {
            throw new IllegalArgumentException("Inputs must not be null");
        }
        if (needle.isEmpty()) {
            return 0;
        }
        if (needle.length() > haystack.length()) {
            return -1;
        }

        for (int start = 0; start <= haystack.length() - needle.length(); start++) {
            int offset = 0;
            while (offset < needle.length()
                    && haystack.charAt(start + offset) == needle.charAt(offset)) {
                offset++;
            }
            if (offset == needle.length()) {
                return start;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(new FindIndexOfFirstOccurrenceInString_28().strStr("sadbutsad", "sad")); // 0
    }
}
