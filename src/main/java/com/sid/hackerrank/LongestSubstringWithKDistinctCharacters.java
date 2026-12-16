package com.sid.hackerrank;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * HackerRank-style: Longest Substring with At Most K Distinct Characters.
 *
 * Problem:
 * Given a string and an integer K, find the length of the longest contiguous
 * substring that contains at most K distinct characters.
 *
 * Sample Test Case 1
 * Input:
 * 2
 * eceba
 * Output: 3
 *
 * Sample Test Case 2
 * Input:
 * 1
 * abccc
 * Output: 3
 *
 * Sample Test Case 3
 * Input:
 * 3
 * aabacbebebe
 * Output: 7
 *
 * Approach: Variable-size sliding window with a HashMap of character
 * frequencies. Shrink the left edge while the window has more than K
 * distinct characters.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(min(N, character set size))
 */
public class LongestSubstringWithKDistinctCharacters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int k = Integer.parseInt(sc.nextLine().trim());
        String s = sc.nextLine();

        System.out.println(longestSubstringLength(s, k));

        sc.close();
    }

    public static int longestSubstringLength(String s, int k) {
        if (s == null || s.isEmpty() || k <= 0) {
            return 0;
        }

        Map<Character, Integer> frequency = new HashMap<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            frequency.put(rightChar, frequency.getOrDefault(rightChar, 0) + 1);

            // Reduce the window until it contains at most K distinct characters.
            while (frequency.size() > k) {
                char leftChar = s.charAt(left);
                int count = frequency.get(leftChar);

                if (count == 1) {
                    frequency.remove(leftChar);
                } else {
                    frequency.put(leftChar, count - 1);
                }

                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
