package com.sid.leetcode.easy;

/**
 * LeetCode 67 - Add Binary
 *
 * Problem definition:
 * Add two binary numbers represented as strings and return their binary sum.
 *
 * Input:
 * Two strings a and b containing binary digits '0' and '1'.
 *
 * Expected output:
 * Return a string representing the binary sum without unnecessary leading zeroes.
 *
 * Rules and constraints:
 * Inputs may have different lengths. Perform addition with carry and do not convert the whole strings into built-in numeric types.
 *
 * Example:
 * a = "1010", b = "1011"
 * "10101".
 *
 * Solution overview:
 * Scan both strings from right to left, adding the current bits and carry. O(max(M, N)) time and O(max(M, N)) output space.
 *
 * Problem link:
 * https://leetcode.com/problems/add-binary/
 */
public class AddBinary_67 {
    public String addBinary(String a, String b) {
        if (a == null || b == null)
            throw new IllegalArgumentException("Inputs must not be null");
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        StringBuilder result = new StringBuilder();
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                char ch = a.charAt(i--);
                if (ch != '0' && ch != '1')
                    throw new IllegalArgumentException("Binary input only");
                sum += ch - '0';
            }
            if (j >= 0) {
                char ch = b.charAt(j--);
                if (ch != '0' && ch != '1')
                    throw new IllegalArgumentException("Binary input only");
                sum += ch - '0';
            }
            result.append(sum % 2);
            carry = sum / 2;
        }
        return result.length() == 0 ? "0" : result.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(new AddBinary_67().addBinary("1010", "1011"));
        // 10101
    }
}
