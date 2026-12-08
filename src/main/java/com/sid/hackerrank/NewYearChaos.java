package com.sid.hackerrank;

/**
 * HackerRank: New Year Chaos.
 * Counts the minimum bribes or reports that the queue is too chaotic.
 *
 * Time Complexity: O(N^2) worst case.
 * Space Complexity: O(1).
 */
public class NewYearChaos {

    public static String minimumBribes(int[] queue) {
        if (queue == null) {
            throw new IllegalArgumentException("Queue must not be null");
        }

        int bribes = 0;
        for (int i = 0; i < queue.length; i++) {
            if (queue[i] - (i + 1) > 2) {
                return "Too chaotic";
            }

            for (int j = Math.max(0, queue[i] - 2); j < i; j++) {
                if (queue[j] > queue[i]) {
                    bribes++;
                }
            }
        }
        return String.valueOf(bribes);
    }

    public static void main(String[] args) {
        System.out.println(minimumBribes(new int[]{2, 1, 5, 3, 4}));
        System.out.println(minimumBribes(new int[]{2, 5, 1, 3, 4}));
    }
}
