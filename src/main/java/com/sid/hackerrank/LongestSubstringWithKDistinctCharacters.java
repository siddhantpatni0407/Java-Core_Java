package com.sid.hackerrank;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Longest Substring with Exactly K Distinct Characters.
 *
 * Problem:
 * Given a string and an integer K, find the length of the longest contiguous
 * substring that contains exactly K distinct characters.
 * Print -1 if no such substring exists.
 *
 * Sample Input:
 * 3
 * aabacbebebe
 *
 * Sample Output:
 * 7
 *
 * Approach: Sliding window with a HashMap of character frequencies.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(min(N, character set size))
 */
public class LongestSubstringWithKDistinctCharacters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt the user before reading K.
        System.out.print("Enter the value of K: ");
        int k = Integer.parseInt(sc.nextLine().trim());

        // Prompt the user before reading the input string.
        System.out.print("Enter the string: ");
        String s = sc.nextLine();

        int result = longestSubstringLength(s, k);
        System.out.println("Length of the longest substring with exactly " + k
                + " distinct characters: " + result);

        sc.close();
    }

    public static int longestSubstringLength(String s, int k) {
        if (s == null || s.isEmpty() || k <= 0) {
            return -1;
        }

        Map<Character, Integer> frequency = new HashMap<>();
        int left = 0;
        int maxLength = -1;

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            frequency.put(rightChar, frequency.getOrDefault(rightChar, 0) + 1);

            // Shrink the window while it contains more than K distinct characters.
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

            // Record the window length only when it contains exactly K distinct characters.
            if (frequency.size() == k) {
                maxLength = Math.max(maxLength, right - left + 1);
            }
        }

        return maxLength;
    }
}
