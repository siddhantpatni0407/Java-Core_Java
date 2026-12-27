package com.sid.leetcode.medium;

/**
 * LeetCode 12 - Integer to Roman
 *
 * Problem definition:
 * Convert a positive integer into its standard Roman numeral representation.
 *
 * Input:
 * An integer num in the supported range from 1 through 3999.
 *
 * Expected output:
 * Return the corresponding Roman numeral string.
 *
 * Rules and constraints:
 * Use the standard symbols I, V, X, L, C, D and M, including subtractive pairs IV, IX, XL, XC, CD and CM.
 *
 * Example:
 * num = 1994
 * "MCMXCIV".
 *
 * Solution overview:
 * Greedily append the largest available numeral value and subtract it from the remaining number. Constant time for the bounded input range.
 *
 * Problem link:
 * https://leetcode.com/problems/integer-to-roman/
 */
public class IntegerToRoman_12 {
    private static final int[] VALUES = {
        1000,
        900,
        500,
        400,
        100,
        90,
        50,
        40,
        10,
        9,
        5,
        4,
        1
    };
    private static final String[] SYMBOLS = {
        "M",
        "CM",
        "D",
        "CD",
        "C",
        "XC",
        "L",
        "XL",
        "X",
        "IX",
        "V",
        "IV",
        "I"
    };
    public String intToRoman(int num) {
        if (num < 1 || num > 3999) {
            throw new IllegalArgumentException("Number must be between 1 and 3999");
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < VALUES.length; i++) {
            while (num >= VALUES[i]) {
                result.append(SYMBOLS[i]);
                num -= VALUES[i];
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(new IntegerToRoman_12().intToRoman(1994));
        // MCMXCIV
    }
}
