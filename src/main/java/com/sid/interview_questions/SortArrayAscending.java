package com.sid.interview_questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Sort an array in ascending order using different approaches.
 *
 * All methods return a new sorted array/list and leave the input unchanged.
 */
public class SortArrayAscending {

    /**
     * Approach 1: Use Arrays.sort() for a primitive int[].
     * Time Complexity: O(n log n)
     * Space Complexity: Depends on the sorting implementation.
     */
    public static int[] sortUsingArraysSort(int[] numbers) {

        if (numbers == null) {
            return null;
        }

        int[] result = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(result);

        return result;
    }

    /**
     * Approach 2: Use Arrays.sort() with Comparator.naturalOrder().
     * Works with wrapper arrays such as Integer[], not primitive int[].
     * Time Complexity: O(n log n)
     * Space Complexity: O(n) for the copied result.
     */
    public static Integer[] sortUsingNaturalOrder(Integer[] numbers) {

        if (numbers == null) {
            return null;
        }

        Integer[] result = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(result, Comparator.naturalOrder());

        return result;
    }

    /**
     * Approach 3: Sort a wrapper array using Java 8 Streams.
     * Time Complexity: O(n log n)
     * Space Complexity: O(n) for the resulting array.
     */
    public static Integer[] sortUsingJava8Streams(Integer[] numbers) {

        if (numbers == null) {
            return null;
        }

        return Arrays.stream(numbers)
                .sorted()
                .toArray(Integer[]::new);
    }

    /**
     * Approach 4: Sort a primitive int[] using IntStream.
     * Time Complexity: O(n log n)
     * Space Complexity: O(n) for the resulting array.
     */
    public static int[] sortUsingJava8IntStream(int[] numbers) {

        if (numbers == null) {
            return null;
        }

        return Arrays.stream(numbers)
                .sorted()
                .toArray();
    }

    /**
     * Approach 5: Sort a primitive int[] using Bubble Sort.
     * Time Complexity: O(n^2), best case O(n) when already sorted.
     * Space Complexity: O(n) for the copied result.
     */
    public static int[] sortUsingBubbleSort(int[] numbers) {

        if (numbers == null) {
            return null;
        }

        int[] result = Arrays.copyOf(numbers, numbers.length);

        for (int i = 0; i < result.length - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < result.length - i - 1; j++) {

                if (result[j] > result[j + 1]) {

                    int temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;

                    swapped = true;
                }
            }

            // Stop early when the array is already sorted.
            if (!swapped) {
                break;
            }
        }

        return result;
    }

    /**
     * Approach 6: Sort a List using List.sort() and natural order.
     * Time Complexity: O(n log n)
     * Space Complexity: O(n) for the copied list.
     */
    public static List<Integer> sortUsingListSort(List<Integer> numbers) {

        if (numbers == null) {
            return null;
        }

        List<Integer> result = new ArrayList<>(numbers);
        result.sort(Comparator.naturalOrder());

        return result;
    }

    public static void main(String[] args) {

        int[] primitiveNumbers = {10, 5, 30, 20, 15, -5, 30};
        Integer[] wrapperNumbers = {10, 5, 30, 20, 15, -5, 30};
        List<Integer> numberList = Arrays.asList(10, 5, 30, 20, 15, -5, 30);

        System.out.println("Original int[]: "
                + Arrays.toString(primitiveNumbers));

        System.out.println("1. Arrays.sort(): "
                + Arrays.toString(sortUsingArraysSort(primitiveNumbers)));

        System.out.println("2. Comparator.naturalOrder(): "
                + Arrays.toString(sortUsingNaturalOrder(wrapperNumbers)));

        System.out.println("3. Java 8 Streams: "
                + Arrays.toString(sortUsingJava8Streams(wrapperNumbers)));

        System.out.println("4. Java 8 IntStream: "
                + Arrays.toString(sortUsingJava8IntStream(primitiveNumbers)));

        System.out.println("5. Bubble Sort: "
                + Arrays.toString(sortUsingBubbleSort(primitiveNumbers)));

        System.out.println("6. List.sort(): "
                + sortUsingListSort(numberList));
    }
}
