package com.sid.leetcode.hard;

/**
 * LeetCode 65 - Valid Number
 *
 * Problem definition:
 * Determine whether a string represents a valid decimal number using optional sign, decimal point and exponent notation.
 *
 * Input:
 * A string s that may contain leading or trailing whitespace.
 *
 * Expected output:
 * Return true if the trimmed string is a valid number; otherwise return false.
 *
 * Rules and constraints:
 * A valid number may be an integer or decimal, optionally followed by e or E and a signed integer exponent. The mantissa must contain at least one digit; an exponent must also contain digits.
 *
 * Example:
 * s = "-90E3"
 * true.
 *
 * Solution overview:
 * Scan the characters while tracking whether digits, a decimal point and an exponent have appeared. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/valid-number/
 */
public class ValidNumber_65 {
    public boolean isNumber(String s) {
        if (s == null)
            return false;
        s = s.trim();
        if (s.isEmpty())
            return false;
        boolean digit = false, dot = false, exponent = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9')
                digit = true;
            else if (ch == '+' || ch == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E')
                    return false;
            } else if (ch == '.') {
                if (dot || exponent)
                    return false;
                dot = true;
            } else if (ch == 'e' || ch == 'E') {
                if (exponent || !digit)
                    return false;
                exponent = true;
                digit = false;
            } else return false;
        }
        return digit;
    }

    public static void main(String[] args) {
        ValidNumber_65 s = new ValidNumber_65();
        System.out.println(s.isNumber("2e10"));
        // true
        System.out.println(s.isNumber("e3"));
        // false
    }
}
