package com.sid.hackerrank;

import java.util.Scanner;

/**
 * HackerRank-style: Minimum Window Substring
 *
 * Problem:
 * Given strings S and T, return the smallest substring of S containing
 * every character of T, including duplicate occurrences. Matching is
 * case-sensitive. Print an empty line if no valid window exists.
 *
 * Sample Test Case 1
 * Input:
 * ADOBECODEBANC
 * ABC
 * Output: BANC
 *
 * Sample Test Case 2 (duplicate characters)
 * Input:
 * aabdec
 * aabc
 * Output: aabdec
 *
 * Sample Test Case 3 (no valid window)
 * Input:
 * hello
 * xyz
 * Output: [empty line]
 *
 * Approach: Sliding window with two pointers and a character-frequency
 * array. Expand the right edge until all required characters are present,
 * then shrink the left edge while the window remains valid.
 *
 * Time Complexity: O(N + M)
 * Space Complexity: O(1) for the fixed UTF-16 character frequency array.
 */
public class MinimumWindowSubstring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String t = sc.nextLine();

        System.out.println(minWindow(s, t));

        sc.close();
    }

    public static String minWindow(String s, String t) {
        if (s == null || t == null || t.isEmpty() || s.length() < t.length()) {
            return "";
        }

        // Frequency required for every character in T.
        int[] frequency = new int[Character.MAX_VALUE + 1];

        for (int i = 0; i < t.length(); i++) {
            frequency[t.charAt(i)]++;
        }

        int left = 0;
        int required = t.length();
        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        // Expand the window by moving right.
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);

            if (frequency[rightChar] > 0) {
                required--;
            }
            frequency[rightChar]--;

            // Current window contains all required character occurrences.
            while (required == 0) {
                int windowLength = right - left + 1;

                if (windowLength < minLength) {
                    minLength = windowLength;
                    startIndex = left;
                }

                // Remove the leftmost character and shrink the window.
                char leftChar = s.charAt(left);
                frequency[leftChar]++;

                if (frequency[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(startIndex, startIndex + minLength);
    }
}
