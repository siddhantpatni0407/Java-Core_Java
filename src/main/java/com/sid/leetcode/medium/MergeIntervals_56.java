package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 56 - Merge Intervals
 *
 * Problem definition:
 * Combine all overlapping intervals so the resulting intervals are mutually non-overlapping and cover the same ranges.
 *
 * Input:
 * An array of intervals, each represented by a start and end value.
 *
 * Expected output:
 * Return the merged intervals in sorted order.
 *
 * Rules and constraints:
 * Intervals that touch or overlap are merged. Input intervals need not be sorted; preserve the complete covered range.
 *
 * Example:
 * intervals = [[1,3],[2,6],[8,10],[15,18]]
 * [[1,6],[8,10],[15,18]].
 *
 * Solution overview:
 * Sort by start value and merge each interval with the last result when their ranges overlap. O(N log N) time and O(N) output space.
 *
 * Problem link:
 * https://leetcode.com/problems/merge-intervals/
 */
public class MergeIntervals_56 {
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0)
            return new int[0][];
        int[][] sorted = Arrays.stream(intervals).map(int[]::clone).toArray(int[][]::new);
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : sorted) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(new MergeIntervals_56().merge(new int[][]{
            {
                1,
                3
            },
            {
                2, 6
            },
            {
                8, 10
            },
            {
                15, 18
            }
        }
        )));
    }
}
