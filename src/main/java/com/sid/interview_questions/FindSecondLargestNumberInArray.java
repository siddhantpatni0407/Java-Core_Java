package com.sid.interview_questions;

import java.util.Arrays;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.TreeSet;

/**
 * Find the second-largest distinct value in an integer array.
 *
 * <p>Duplicate occurrences of the largest value do not count as the second-largest value.</p>
 */
public class FindSecondLargestNumberInArray {

    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 34, 89, 45, -5};

        System.out.println("Single pass: " + findSecondLargestUsingSinglePass(numbers));
        System.out.println("Sorting: " + findSecondLargestUsingSorting(numbers));
        System.out.println("TreeSet: " + findSecondLargestUsingTreeSet(numbers));
    }

    /**
     * Approach 1: Track the largest and second-largest distinct values.
     * Time: O(n), auxiliary space: O(1).
     */
    public static int findSecondLargestUsingSinglePass(int[] numbers) {
        validate(numbers);

        Integer largest = null;
        Integer secondLargest = null;

        for (int number : numbers) {
            if (largest == null || number > largest) {
                secondLargest = largest;
                largest = number;
            } else if (number < largest
                    && (secondLargest == null || number > secondLargest)) {
                secondLargest = number;
            }
        }

        return secondLargest != null
                ? secondLargest
                : throwNoSecondLargest();
    }

    /**
     * Approach 2: Sort a copy, then scan backward for the next distinct value.
     * Time: O(n log n), auxiliary space: O(n) for the copy.
     */
    public static int findSecondLargestUsingSorting(int[] numbers) {
        validate(numbers);

        int[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);
        int largest = sorted[sorted.length - 1];

        for (int index = sorted.length - 2; index >= 0; index--) {
            if (sorted[index] < largest) {
                return sorted[index];
            }
        }

        return throwNoSecondLargest();
    }

    /**
     * Approach 3: Use a TreeSet to retain distinct values in sorted order.
     * Time: O(n log n), auxiliary space: O(n).
     */
    public static int findSecondLargestUsingTreeSet(int[] numbers) {
        validate(numbers);

        TreeSet<Integer> distinctNumbers = new TreeSet<>();
        for (int number : numbers) {
            distinctNumbers.add(number);
        }

        if (distinctNumbers.size() < 2) {
            return throwNoSecondLargest();
        }

        return distinctNumbers.lower(distinctNumbers.last());
    }

    private static void validate(int[] numbers) {
        Objects.requireNonNull(numbers, "Input array must not be null");
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Input array must not be empty");
        }
    }

    private static int throwNoSecondLargest() {
        throw new IllegalArgumentException("Array must contain at least two distinct values");
    }
}
