package com.sid.leetcode.hard;

/**
 * LeetCode 72 - Edit Distance
 *
 * Problem definition:
 * Find the minimum number of single-character edits needed to transform one string into another.
 *
 * Input:
 * Two strings word1 and word2.
 *
 * Expected output:
 * Return the minimum number of operations required.
 *
 * Rules and constraints:
 * The allowed operations are insertion of a character, deletion of a character, and replacement of a character. Each operation has unit cost; either string may be empty.
 *
 * Example:
 * word1 = "horse", word2 = "ros"
 * 3.
 *
 * Solution overview:
 * Use dynamic programming over string prefixes; each state considers insert, delete and replace. O(M*N) time and O(N) space with a rolling row.
 *
 * Problem link:
 * https://leetcode.com/problems/edit-distance/
 */
public class EditDistance_72 {
    public int minDistance(String word1, String word2) {
        if (word1 == null || word2 == null)
            throw new IllegalArgumentException("Words must not be null");
        int m = word1.length(), n = word2.length();
        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++)
            dp[j] = j;
        for (int i = 1; i <= m; i++) {
            int diagonal = dp[0];
            dp[0] = i;
            for (int j = 1; j <= n; j++) {
                int old = dp[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1))
                    dp[j] = diagonal;
                else dp[j] = 1 + Math.min(diagonal, Math.min(dp[j], dp[j - 1]));
                diagonal = old;
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(new EditDistance_72().minDistance("horse", "ros"));
        // 3
    }
}
