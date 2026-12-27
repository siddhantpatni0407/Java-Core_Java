package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 56 - Merge Intervals. Sorts intervals and merges overlaps. */
public class MergeIntervals_56 {
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return new int[0][];
        int[][] sorted = Arrays.stream(intervals).map(int[]::clone).toArray(int[][]::new);
        Arrays.sort(sorted, (a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : sorted) {
            if (merged.isEmpty() || merged.get(merged.size()-1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.get(merged.size()-1)[1] = Math.max(merged.get(merged.size()-1)[1], interval[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(new MergeIntervals_56().merge(new int[][]{{1,3},{2,6},{8,10},{15,18}})));
    }
}
