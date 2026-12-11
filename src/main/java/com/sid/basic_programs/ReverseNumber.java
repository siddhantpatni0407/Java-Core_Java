package com.sid.basic_programs;

/** Reverse an integer while preserving its sign and detecting 32-bit overflow. */
public class ReverseNumber {
    public static int reverse(int number) {
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;
            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > 7)
                    || reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            reversed = reversed * 10 + digit;
            number /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        System.out.println(reverse(12345));  // 54321
        System.out.println(reverse(-907));  // -709
        System.out.println(reverse(1534236469)); // 0: overflow
    }
}
