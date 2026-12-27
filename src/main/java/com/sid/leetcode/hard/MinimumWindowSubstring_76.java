package com.sid.leetcode.hard;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 76 - Minimum Window Substring
 *
 * Problem definition:
 * Find the shortest substring of s that contains every character from t, including repeated characters with their required frequencies.
 *
 * Input:
 * Two strings s and t.
 *
 * Expected output:
 * Return the minimum-length qualifying substring, or an empty string if no such window exists.
 *
 * Rules and constraints:
 * The window must contain all characters of t with their multiplicities. Characters may appear in any order inside the window; if several minimum windows exist, return any one.
 *
 * Example:
 * s = "ADOBECODEBANC", t = "ABC"
 * "BANC".
 *
 * Solution overview:
 * Expand and contract a sliding window while tracking required character counts. O(N + M) expected time and O(alphabet size) space.
 *
 * Problem link:
 * https://leetcode.com/problems/minimum-window-substring/
 */
public class MinimumWindowSubstring_76 {
    public String minWindow(String s, String t) {
        if (s == null || t == null || t.isEmpty() || s.length() < t.length())
            return "";
        Map<Character, Integer> need = new HashMap<>();
        for (char ch : t.toCharArray())
            need.merge(ch, 1, Integer::sum);
        int missing = t.length(), left = 0, bestStart = 0, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (need.containsKey(ch)) {
                if (need.get(ch) > 0)
                    missing--;
                need.put(ch, need.get(ch) - 1);
            } while (missing == 0) {
                int length = right - left + 1;
                if (length < bestLength) {
                    bestLength = length;
                    bestStart = left;
                }
                char remove = s.charAt(left++);
                if (need.containsKey(remove)) {
                    need.put(remove, need.get(remove) + 1);
                    if (need.get(remove) > 0)
                        missing++;
                }
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
    }

    public static void main(String[] args) {
        System.out.println(new MinimumWindowSubstring_76().minWindow("ADOBECODEBANC", "ABC"));
        // BANC
    }
}
