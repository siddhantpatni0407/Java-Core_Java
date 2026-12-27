package com.sid.leetcode.hard;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 87 - Scramble String
 *
 * Problem definition:
 * Determine whether one string can be transformed into another by recursively splitting substrings into two non-empty parts and optionally swapping the two parts.
 *
 * Input:
 * Two strings s1 and s2.
 *
 * Expected output:
 * Return true if s2 can be obtained from s1 by a sequence of allowed recursive splits and swaps.
 *
 * Rules and constraints:
 * Every split divides a substring into two non-empty pieces. The two resulting pieces may remain in order or be swapped; character counts must remain the same.
 *
 * Example:
 * s1 = "great", s2 = "rgeat"
 * true.
 *
 * Solution overview:
 * Use recursive partition testing with memoization and character-frequency pruning. The state space is polynomial in the string lengths, with O(N cubed) typical DP work.
 *
 * Problem link:
 * https://leetcode.com/problems/scramble-string/
 */
public class ScrambleString_87 {
    private final Map<String, Boolean> memo = new HashMap<>();
    public boolean isScramble(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length())
            return false;
        memo.clear();
        return solve(s1, s2);
    }

    private boolean solve(String a, String b) {
        if (a.equals(b))
            return true;
        if (a.length() != b.length())
            return false;
        String key = a + "#" + b;
        Boolean cached = memo.get(key);
        if (cached != null)
            return cached;
        int[] count = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i)]++;
            count[b.charAt(i)]--;
        }
        for (int value : count)
            if (value != 0) {
                memo.put(key, false);
            return false;
        }
        int n = a.length();
        for (int split = 1; split < n; split++) {
            if ((solve(a.substring(0, split), b.substring(0, split)) && solve(a.substring(split), b.substring(split))) || (solve(a.substring(0, split), b.substring(n - split)) && solve(a.substring(split), b.substring(0, n - split)))) {
                memo.put(key, true);
                return true;
            }
        }
        memo.put(key, false);
        return false;
    }

    public static void main(String[] args) {
        System.out.println(new ScrambleString_87().isScramble("great", "rgeat"));
        // true
    }
}
