package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 57 - Insert Interval
 *
 * Problem definition:
 * Insert a new interval into a list of sorted, pairwise non-overlapping intervals and merge it with any intervals it overlaps.
 *
 * Input:
 * A sorted array of non-overlapping intervals and a new interval to insert.
 *
 * Expected output:
 * Return the updated sorted interval list after merging overlaps.
 *
 * Rules and constraints:
 * The original intervals are sorted by start and do not overlap. The new interval may overlap several of them or none.
 *
 * Example:
 * intervals = [[1,3],[6,9]], newInterval = [2,5]
 * [[1,5],[6,9]].
 *
 * Solution overview:
 * Append intervals before the new range, merge all overlapping intervals, then append the remaining intervals. O(N) time and O(N) output space.
 *
 * Problem link:
 * https://leetcode.com/problems/insert-interval/
 */
public class InsertInterval_57 {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        while (intervals != null && i < intervals.length && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i++].clone());
        }
        int start = newInterval[0], end = newInterval[1];
        while (intervals != null && i < intervals.length && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        result.add(new int[]{
            start,
            end
        }
        );
        while (intervals != null && i < intervals.length)
            result.add(intervals[i++].clone());
        return result.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] result = new InsertInterval_57().insert(new int[][]{
            {
                1,
                3
            },
            {
                6, 9
            }
        }, new int[]{
            2,
            5
        }
        );
        System.out.println(java.util.Arrays.deepToString(result));
    }
}
