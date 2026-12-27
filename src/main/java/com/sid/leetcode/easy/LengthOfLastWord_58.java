package com.sid.leetcode.easy;

/** LeetCode 58 - Length of Last Word. Scans backwards and ignores trailing spaces. */
public class LengthOfLastWord_58 {
    public int lengthOfLastWord(String s) {
        if (s == null) return 0;
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') i--;
        int length = 0;
        while (i >= 0 && s.charAt(i) != ' ') { length++; i--; }
        return length;
    }
    public static void main(String[] args) {
        System.out.println(new LengthOfLastWord_58().lengthOfLastWord("Hello World  ")); // 5
    }
}
