package com.sid.leetcode.medium;

/**
 * LeetCode 8 - String to Integer (atoi)
 *
 * Problem definition:
 * Parse the initial numeric portion of a string using the rules of a 32-bit signed atoi conversion.
 *
 * Input:
 * A string s.
 *
 * Expected output:
 * Return the parsed signed 32-bit integer.
 *
 * Rules and constraints:
 * Skip leading spaces, accept at most one sign, consume consecutive digits, stop at the first non-digit after parsing starts, return zero when no digits are consumed, and clamp overflow to the integer range.
 *
 * Example:
 * s = "   -42 with words"
 * -42.
 *
 * Solution overview:
 * Scan the string once, accumulate digits and clamp as soon as overflow would occur. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/string-to-integer-atoi/
 */
public class StringToInteger_8 {
    public int myAtoi(String str) {
        if (str == null || str.isEmpty())
            return 0;
        int index = 0, length = str.length();
        long result = 0;
        int sign = 1;
        // Step 1: Skip leading whitespaces
        while (index < length && str.charAt(index) == ' ') {
            index++;
        }
        // Step 2: Check optional sign
        if (index < length && (str.charAt(index) == '+' || str.charAt(index) == '-')) {
            sign = (str.charAt(index) == '-') ? -1 : 1;
            index++;
        }
        // Step 3: Parse digits and build the number
        while (index < length && isDigit(str.charAt(index))) {
            result = result * 10 + (str.charAt(index) - '0');
            // Step 4: Handle overflow
            if (sign == 1 && result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign == -1 && -result < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            index++;
        }
        return(int)(sign * result);
    }
    // Helper method to check if a character is a digit
    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    public static void main(String[] args) {
        StringToInteger_8 converter = new StringToInteger_8();
        // Test cases
        System.out.println(converter.myAtoi("42"));
        // 42
        System.out.println(converter.myAtoi("   -42"));
        // -42
        System.out.println(converter.myAtoi("4193 with words"));
        // 4193
        System.out.println(converter.myAtoi("words and 987"));
        // 0
        System.out.println(converter.myAtoi("-91283472332"));
        // -2147483648
        System.out.println(converter.myAtoi("+0 123"));
        // 0
    }
}
