package com.sid.basic_programs;

/** Calculate an integer base raised to a non-negative exponent using exponentiation by squaring. */
public class PowerOfNumber {
    public static long power(long base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        long result = 1;
        long factor = base;
        int remaining = exponent;
        while (remaining > 0) {
            if ((remaining & 1) == 1) {
                result = Math.multiplyExact(result, factor);
            }
            remaining >>>= 1;
            if (remaining > 0) {
                factor = Math.multiplyExact(factor, factor);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(power(2, 10)); // 1024
        System.out.println(power(5, 0));  // 1
    }
}
