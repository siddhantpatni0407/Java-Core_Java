package com.sid.interview_questions;

import java.util.HashSet;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Arrays;
import java.util.TreeSet;
import java.util.stream.IntStream;

/**
 * Find the Nth-highest distinct value in an integer array.
 *
 * <p>Rank is one-based: n = 1 returns the largest distinct value, n = 2 returns
 * the second-largest distinct value, and so on. Duplicate values count only once.</p>
 */
public class FindNthHighestNumberInArray {

    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 34, 89, 45, -5, 100};
        int rank = 3;

        System.out.println("Sorting: " + findNthHighestUsingSorting(numbers, rank));
        System.out.println("TreeSet: " + findNthHighestUsingTreeSet(numbers, rank));
        System.out.println("Min heap: " + findNthHighestUsingMinHeap(numbers, rank));
        System.out.println("Streams: " + findNthHighestUsingStreams(numbers, rank));
    }

    /**
     * Approach 1: Sort a copy in ascending order, skipping duplicates from the end.
     * Time: O(n log n), auxiliary space: O(n) for the copy.
     */
    public static int findNthHighestUsingSorting(int[] numbers, int rank) {
        validate(numbers, rank);

        int[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);

        int distinctRank = 0;
        Integer previous = null;

        for (int index = sorted.length - 1; index >= 0; index--) {
            int current = sorted[index];
            if (previous == null || current != previous) {
                distinctRank++;
                if (distinctRank == rank) {
                    return current;
                }
                previous = current;
            }
        }

        throw insufficientDistinctValues(rank);
    }

    /**
     * Approach 2: Store distinct values in a reverse-ordered TreeSet.
     * Time: O(n log n), auxiliary space: O(n).
     */
    public static int findNthHighestUsingTreeSet(int[] numbers, int rank) {
        validate(numbers, rank);

        TreeSet<Integer> descending = new TreeSet<>();
        for (int number : numbers) {
            descending.add(number);
        }

        if (descending.size() < rank) {
            throw insufficientDistinctValues(rank);
        }

        return descending.stream()
                .skip(rank - 1L)
                .findFirst()
                .orElseThrow(() -> insufficientDistinctValues(rank));
    }

    /**
     * Approach 3: Maintain a min-heap containing only the largest rank distinct values.
     * Time: O(n log rank), auxiliary space: O(n) for duplicate tracking plus O(rank) for the heap.
     */
    public static int findNthHighestUsingMinHeap(int[] numbers, int rank) {
        validate(numbers, rank);

        Set<Integer> seen = new HashSet<>();
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int number : numbers) {
            if (seen.add(number)) {
                minHeap.offer(number);
                if (minHeap.size() > rank) {
                    minHeap.poll();
                }
            }
        }

        if (minHeap.size() < rank) {
            throw insufficientDistinctValues(rank);
        }

        return minHeap.peek();
    }

    /**
     * Approach 4: Use IntStream with distinct, descending sort and skip.
     * Time: O(n log n), auxiliary space: O(n).
     */
    public static int findNthHighestUsingStreams(int[] numbers, int rank) {
        validate(numbers, rank);

        return IntStream.of(numbers)
                .distinct()
                .boxed()
                .sorted((first, second) -> Integer.compare(second, first))
                .skip(rank - 1L)
                .mapToInt(Integer::intValue)
                .findFirst()
                .orElseThrow(() -> insufficientDistinctValues(rank));
    }

    private static void validate(int[] numbers, int rank) {
        Objects.requireNonNull(numbers, "Input array must not be null");
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Input array must not be empty");
        }
        if (rank < 1) {
            throw new IllegalArgumentException("Rank must be greater than zero");
        }
    }

    private static IllegalArgumentException insufficientDistinctValues(int rank) {
        return new IllegalArgumentException(
                "Array does not contain enough distinct values for rank " + rank);
    }
}
