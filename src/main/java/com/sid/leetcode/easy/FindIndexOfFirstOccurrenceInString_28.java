package com.sid.leetcode.easy;

/**
 * LeetCode 28 - Find the Index of the First Occurrence in a String
 *
 * Problem definition:
 * Find the first position where a pattern string appears as a contiguous substring of another string.
 *
 * Input:
 * Two strings haystack and needle.
 *
 * Expected output:
 * Return the starting index of the first occurrence, or -1 when needle is not found.
 *
 * Rules and constraints:
 * An empty needle is considered to occur at index zero. Matching is exact and case-sensitive.
 *
 * Example:
 * haystack = "sadbutsad", needle = "sad"
 * 0.
 *
 * Solution overview:
 * Scan each possible starting position and compare the following characters. O(N*M) worst-case time and O(1) auxiliary space.
 *
 * Problem link:
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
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
            while (offset < needle.length() && haystack.charAt(start + offset) == needle.charAt(offset)) {
                offset++;
            }
            if (offset == needle.length()) {
                return start;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(new FindIndexOfFirstOccurrenceInString_28().strStr("sadbutsad", "sad"));
        // 0
    }
}
