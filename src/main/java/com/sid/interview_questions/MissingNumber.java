package com.sid.interview_questions;

/**
 * Find the missing number in an array containing distinct numbers
 * from the range 0 to N, with exactly one number missing.
 *
 * Example:
 * Input  : [3, 0, 1]
 * Output : 2
 *
 * Approach:
 * XOR all numbers from 0 to N and XOR them with every array element.
 * Equal values cancel each other because x ^ x = 0, leaving the
 * missing number.
 *
 * Time Complexity : O(N)
 * Space Complexity: O(1)
 *
 * @author Siddhant Patni
 */
public class MissingNumber {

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

    public static void main(String[] args) {
        int[] numbers = {3, 0, 1};

        int missingNumber = findMissingNumber(numbers);

        System.out.println("Missing number: " + missingNumber);
    }
}
