package com.sid.leetcode.hard;

/**
 * LeetCode 97 - Interleaving String
 *
 * Problem definition:
 * Determine whether a third string can be formed by interleaving two source strings while preserving the order of characters from each source.
 *
 * Input:
 * Strings s1, s2 and s3.
 *
 * Expected output:
 * Return true if s3 is a valid interleaving of s1 and s2, otherwise false.
 *
 * Rules and constraints:
 * Characters from each source string must remain in their original relative order. The length of s3 must equal the combined lengths of s1 and s2.
 *
 * Example:
 * s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
 * true.
 *
 * Solution overview:
 * Use dynamic programming over prefixes of both source strings, storing whether they can form each prefix of s3. O(M*N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/interleaving-string/
 */
public class InterleavingString_97 {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1 == null || s2 == null || s3 == null)
            return false;
        int m = s1.length(), n = s2.length();
        if (m + n != s3.length())
            return false;
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int j = 1; j <= n; j++)
            dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        for (int i = 1; i <= m; i++) {
            dp[0] = dp[0] && s1.charAt(i - 1) == s3.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                char target = s3.charAt(i + j - 1);
                dp[j] = (dp[j] && s1.charAt(i - 1) == target) || (dp[j - 1] && s2.charAt(j - 1) == target);
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(new InterleavingString_97().isInterleave("aabcc", "dbbca", "aadbbcbcac"));
        // true
    }
}
