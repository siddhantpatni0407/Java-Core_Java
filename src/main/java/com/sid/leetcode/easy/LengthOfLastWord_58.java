package com.sid.leetcode.easy;

/**
 * LeetCode 58 - Length of Last Word
 *
 * Problem definition:
 * Find the length of the final word in a string containing words separated by spaces.
 *
 * Input:
 * A string s containing English letters and spaces.
 *
 * Expected output:
 * Return the number of characters in the last word.
 *
 * Rules and constraints:
 * A word is a maximal non-empty sequence of non-space characters. The string may have leading or trailing spaces.
 *
 * Example:
 * s = "Hello World  "
 * 5.
 *
 * Solution overview:
 * Scan backward, first skipping trailing spaces and then counting characters in the final word. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/length-of-last-word/
 */
public class LengthOfLastWord_58 {
    public int lengthOfLastWord(String s) {
        if (s == null)
            return 0;
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ')
            i--;
        int length = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        return length;
    }

    public static void main(String[] args) {
        System.out.println(new LengthOfLastWord_58().lengthOfLastWord("Hello World  "));
        // 5
    }
}
