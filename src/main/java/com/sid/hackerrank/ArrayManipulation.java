package com.sid.hackerrank;

/** HackerRank: Array Manipulation. Difference-array solution: O(N + Q) time, O(N) space. */
public class ArrayManipulation {
    /** Queries use 1-based inclusive ranges: {start, end, increment}. */
    public static long arrayManipulation(int size, int[][] queries) {
        if (size < 0 || queries == null)
            throw new IllegalArgumentException("Size and queries must be valid");
        long[] difference = new long[size + 2];
        for (int[] query : queries) {
            if (query == null || query.length != 3)
                throw new IllegalArgumentException("Each query must contain start, end and increment");
            int start = query[0], end = query[1];
            long increment = query[2];
            if (start < 1 || end < start || end > size)
                throw new IllegalArgumentException("Query range is outside the array");
            difference[start] += increment;
            difference[end + 1] -= increment;
        }
        long maximum = Long.MIN_VALUE, current = 0;
        for (int i = 1; i <= size; i++) {
            current += difference[i];
            maximum = Math.max(maximum, current);
        }
        return size == 0 ? 0 : maximum;
    }

    public static void main(String[] args) {
        int[][] queries = {{1, 2, 100}, {2, 5, 100}, {3, 4, 100}};
        System.out.println(arrayManipulation(5, queries)); // 200
    }
}
