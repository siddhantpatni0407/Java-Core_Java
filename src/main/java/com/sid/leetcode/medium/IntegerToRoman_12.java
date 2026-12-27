package com.sid.leetcode.medium;

/**
 * LeetCode 12 - Integer to Roman.
 * Greedily consumes Roman numeral values from largest to smallest,
 * including the subtractive pairs (IV, IX, XL, XC, CD and CM).
 *
 * Time: O(1) for the bounded range 1..3999, Space: O(1).
 */
public class IntegerToRoman_12 {

    private static final int[] VALUES = {
            1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1
    };
    private static final String[] SYMBOLS = {
            "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"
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
        System.out.println(new IntegerToRoman_12().intToRoman(1994)); // MCMXCIV
    }
}
