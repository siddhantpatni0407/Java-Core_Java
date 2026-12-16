package com.sid.hackerrank;

import java.util.Scanner;

/**
 * HackerRank: Valid Anagram Check
 *
 * Problem:
 * Given two strings containing lowercase English letters, determine whether
 * the second string is an anagram of the first. Anagrams contain the same
 * characters with the same frequencies, regardless of order.
 *
 * Sample Test Case 1
 * Input:
 * anagram
 * nagaram
 * Output: YES
 *
 * Sample Test Case 2
 * Input:
 * rat
 * car
 * Output: NO
 *
 * Sample Test Case 3 (different lengths)
 * Input:
 * ab
 * aab
 * Output: NO
 *
 * Approach: Count each character in the first string and decrement its
 * frequency for the second string. All frequencies must finish at zero.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) - fixed array of 26 lowercase English letters.
 */
public class ValidAnagramCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        System.out.println(isAnagram(s1, s2) ? "YES" : "NO");

        sc.close();
    }

    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }

        int[] frequency = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException(
                        "Input must contain lowercase English letters only");
            }
            frequency[ch - 'a']++;
        }

        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException(
                        "Input must contain lowercase English letters only");
            }
            frequency[ch - 'a']--;
        }

        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
