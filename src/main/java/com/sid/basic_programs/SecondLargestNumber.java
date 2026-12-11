package com.sid.basic_programs;

/** Find the second-largest distinct value in an integer array in one pass. */
public class SecondLargestNumber {
    public static int secondLargest(int[] numbers) {
        if (numbers == null || numbers.length < 2) {
            throw new IllegalArgumentException("At least two distinct values are required");
        }
        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;
        for (int number : numbers) {
            if (number > largest) {
                secondLargest = largest;
                largest = number;
            } else if (number < largest && number > secondLargest) {
                secondLargest = number;
            }
        }
        if (secondLargest == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Array must contain at least two distinct values");
        }
        return (int) secondLargest;
    }

    public static void main(String[] args) {
        System.out.println(secondLargest(new int[]{10, 5, 20, 20, 8})); // 10
    }
}
