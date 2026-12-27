package com.sid.leetcode.medium;

/**
 * LeetCode 43 - Multiply Strings
 *
 * Problem definition:
 * Multiply two non-negative integers represented as decimal strings without converting the full strings to numeric types.
 *
 * Input:
 * Two non-empty decimal strings num1 and num2.
 *
 * Expected output:
 * Return their product as a decimal string.
 *
 * Rules and constraints:
 * Do not use BigInteger or parse either entire input into a built-in numeric type. The output must not contain unnecessary leading zeroes; zero is represented as "0".
 *
 * Example:
 * num1 = "123", num2 = "456"
 * "56088".
 *
 * Solution overview:
 * Perform grade-school multiplication into an integer digit array. O(M*N) time and O(M+N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/multiply-strings/
 */
public class MultiplyStrings_43 {
    public String multiply(String num1, String num2) {
        if (num1 == null || num2 == null || !isDigits(num1) || !isDigits(num2)) {
            throw new IllegalArgumentException("Inputs must be non-empty decimal strings");
        }
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }
        int m = num1.length();
        int n = num2.length();
        int[] product = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int value = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int sum = value + product[i + j + 1];
                product[i + j + 1] = sum % 10;
                product[i + j] += sum / 10;
            }
        }
        StringBuilder result = new StringBuilder();
        int index = 0;
        while (index < product.length - 1 && product[index] == 0)
            index++;
        for (; index < product.length; index++)
            result.append(product[index]);
        return result.toString();
    }

    private boolean isDigits(String value) {
        if (value.isEmpty())
            return false;
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch < '0' || ch > '9')
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(new MultiplyStrings_43().multiply("123", "456"));
        // 56088
    }
}
