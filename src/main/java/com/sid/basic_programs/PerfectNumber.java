package com.sid.basic_programs;

/** Check whether a positive integer equals the sum of its proper positive divisors. */
public class PerfectNumber {
    public static boolean isPerfect(int number) {
        if (number <= 1) {
            return false;
        }
        long divisorSum = 1;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                divisorSum += divisor;
                int pairedDivisor = number / divisor;
                if (pairedDivisor != divisor) {
                    divisorSum += pairedDivisor;
                }
            }
        }
        return divisorSum == number;
    }

    public static void main(String[] args) {
        System.out.println(isPerfect(6));  // true
        System.out.println(isPerfect(28)); // true
        System.out.println(isPerfect(12)); // false
    }
}
