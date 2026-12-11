package com.sid.basic_programs;

/** Calculate the sum of the decimal digits of an integer. */
public class SumOfDigits {
    public static int sumOfDigits(int number) {
        long value = Math.abs((long) number);
        int sum = 0;
        while (value > 0) {
            sum += value % 10;
            value /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumOfDigits(12345)); // 15
        System.out.println(sumOfDigits(-908));  // 17
    }
}
