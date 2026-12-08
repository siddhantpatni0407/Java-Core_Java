package com.sid.interview_questions;

import java.util.Arrays;

/**
 * Find the missing number in an array containing distinct numbers
 * from the range 0 to N, with exactly one number missing.
 * <p>
 * Example:
 * Input  : [3, 0, 1]
 * Output : 2
 * <p>
 * Approach 1: XOR
 * XOR all numbers from 0 to N and XOR them with every array element.
 * Equal values cancel each other because x ^ x = 0, leaving the
 * missing number.
 * <p>
 * Time Complexity : O(N)
 * Space Complexity: O(1)
 * <p>
 * Approach 2: Java 8 Stream API (Sum)
 * Calculate the expected sum of all numbers from 0 to N, then subtract
 * the sum of the array elements using Arrays.stream().
 * <p>
 * Time Complexity : O(N)
 * Space Complexity: O(1) auxiliary space
 * <p>
 * Assumption: The input contains distinct values from 0 to N, with
 * exactly one value missing.
 *
 * @author Siddhant Patni
 */
public class MissingNumber {

    /**
     * Finds the missing number using the XOR approach.
     */
    public static int findMissingNumber(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }

        int n = numbers.length;
        int missingNumber = n;

        for (int i = 0; i < n; i++) {
            missingNumber ^= i;
            missingNumber ^= numbers[i];
        }

        return missingNumber;
    }

    /**
     * Finds the missing number using Java 8 Stream API.
     */
    public static int findMissingNumberUsingStreams(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }

        long n = numbers.length;
        long expectedSum = n * (n + 1) / 2;
        long actualSum = Arrays.stream(numbers)
                .asLongStream()
                .sum();

        return (int) (expectedSum - actualSum);
    }

    public static void main(String[] args) {
        int[] numbers = {3, 0, 1};

        System.out.println("Missing number using XOR: "
                + findMissingNumber(numbers));

        System.out.println("Missing number using Java 8 Streams: "
                + findMissingNumberUsingStreams(numbers));
    }
}
