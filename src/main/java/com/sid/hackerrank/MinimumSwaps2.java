package com.sid.hackerrank;

/** HackerRank: Minimum Swaps 2. O(N) time and O(1) extra space. */
public class MinimumSwaps2 {
    /** Sorts the supplied permutation in place and returns the minimum swap count. */
    public static int minimumSwaps(int[] values) {
        if (values == null) throw new IllegalArgumentException("Input must not be null");
        int swaps = 0;
        for (int i = 0; i < values.length; i++) {
            while (values[i] != i + 1) {
                int target = values[i] - 1;
                if (target < 0 || target >= values.length)
                    throw new IllegalArgumentException("Values must be a permutation of 1..N");
                if (values[target] == values[i])
                    throw new IllegalArgumentException("Input must not contain duplicates");
                int temp = values[i];
                values[i] = values[target];
                values[target] = temp;
                swaps++;
            }
        }
        return swaps;
    }

    public static void main(String[] args) {
        System.out.println(minimumSwaps(new int[]{4, 3, 1, 2})); // 3
    }
}
