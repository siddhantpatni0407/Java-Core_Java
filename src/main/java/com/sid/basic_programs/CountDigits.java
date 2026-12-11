package com.sid.basic_programs;

/** Count the digits in an integer, including correct handling of zero and negatives. */
public class CountDigits {
    public static int countDigits(int number) {
        long value = Math.abs((long) number);
        int count = 0;
        do {
            count++;
            value /= 10;
        } while (value > 0);
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countDigits(123456)); // 6
        System.out.println(countDigits(0));      // 1
        System.out.println(countDigits(-42));    // 2
    }
}
