package com.sid.interview_questions;

import java.util.Arrays;
import java.util.Objects;

/**
 * Find the largest value in an integer array using different approaches.
 *
 * <p>All approaches preserve the input array. An empty array is rejected.</p>
 */
public class FindLargestNumberInArray {

    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 34, 89, -5};

        System.out.println("Single pass: " + findLargestUsingSinglePass(numbers));
        System.out.println("Sorting: " + findLargestUsingSorting(numbers));
        System.out.println("Streams: " + findLargestUsingStreams(numbers));
    }

    /**
     * Approach 1: Track the maximum while traversing the array.
     * Time: O(n), auxiliary space: O(1).
     */
    public static int findLargestUsingSinglePass(int[] numbers) {
        validate(numbers);

        int largest = numbers[0];
        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }
        return largest;
    }

    /**
     * Approach 2: Sort a copy and return its last element.
     * Time: O(n log n), auxiliary space: O(n) for the copy.
     */
    public static int findLargestUsingSorting(int[] numbers) {
        validate(numbers);

        int[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);
        return sorted[sorted.length - 1];
    }

    /**
     * Approach 3: Use the Stream API.
     * Time: O(n), auxiliary space: O(1) apart from stream implementation details.
     */
    public static int findLargestUsingStreams(int[] numbers) {
        validate(numbers);

        return Arrays.stream(numbers)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("Array must not be empty"));
    }

    private static void validate(int[] numbers) {
        Objects.requireNonNull(numbers, "Input array must not be null");
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Input array must not be empty");
        }
    }
}
