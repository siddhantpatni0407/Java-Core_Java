package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.List;

/** LeetCode 57 - Insert Interval. Merges the new interval into sorted disjoint intervals. */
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
        result.add(new int[]{start, end});
        while (intervals != null && i < intervals.length) result.add(intervals[i++].clone());
        return result.toArray(new int[0][]);
    }
    public static void main(String[] args) {
        int[][] result = new InsertInterval_57().insert(new int[][]{{1,3},{6,9}}, new int[]{2,5});
        System.out.println(java.util.Arrays.deepToString(result));
    }
}
