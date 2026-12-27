package com.sid.leetcode.hard;

/**
 * LeetCode 44 - Wildcard Matching
 *
 * Problem definition:
 * Determine whether an input string matches a pattern containing '?' and '*' wildcard characters.
 *
 * Input:
 * A string s and a pattern p.
 *
 * Expected output:
 * Return true if the entire string matches the entire pattern; otherwise return false.
 *
 * Rules and constraints:
 * '?' matches exactly one character. '*' matches any sequence of characters, including an empty sequence. Matching must consume both complete inputs.
 *
 * Example:
 * s = "adceb", p = "*a*b"
 * true.
 *
 * Solution overview:
 * Use dynamic programming where '*' can match no character or extend its match by one character. O(M*N) time and O(N) space with rolling rows.
 *
 * Problem link:
 * https://leetcode.com/problems/wildcard-matching/
 */
public class WildcardMatching_44 {
    public boolean isMatch(String s, String p) {
        if (s == null || p == null)
            return false;
        int textLength = s.length();
        int patternLength = p.length();
        boolean[] previous = new boolean[patternLength + 1];
        previous[0] = true;
        // A leading sequence of '*' can match an empty input string.
        for (int j = 1; j <= patternLength; j++) {
            previous[j] = previous[j - 1] && p.charAt(j - 1) == '*';
        }
        for (int i = 1; i <= textLength; i++) {
            boolean[] current = new boolean[patternLength + 1];
            for (int j = 1; j <= patternLength; j++) {
                char token = p.charAt(j - 1);
                if (token == '*') {
                    // '*' consumes no character (previous[j]) or one more (current[j - 1]).
                    current[j] = previous[j] || current[j - 1];
                } else if (token == '?' || token == s.charAt(i - 1)) {
                    current[j] = previous[j - 1];
                }
            }
            previous = current;
        }
        return previous[patternLength];
    }

    public static void main(String[] args) {
        System.out.println(new WildcardMatching_44().isMatch("adceb", "*a*b"));
        // true
        System.out.println(new WildcardMatching_44().isMatch("acdcb", "a*c?b"));
        // false
    }
}
