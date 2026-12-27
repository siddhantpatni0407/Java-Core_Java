package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 90 - Subsets II
 *
 * Problem definition:
 * Generate every distinct subset of an integer array that may contain duplicate values.
 *
 * Input:
 * An integer array nums that may contain repeated elements.
 *
 * Expected output:
 * Return the collection of all unique subsets in any order.
 *
 * Rules and constraints:
 * A value may be selected no more often than it appears in the input. Different selection paths that produce the same values must not create duplicate subsets.
 *
 * Example:
 * nums = [1, 2, 2]
 * [[], [1], [2], [1,2], [2,2], [1,2,2]].
 *
 * Solution overview:
 * Sort the input and skip equal values at the same recursion depth during backtracking. O(N*2^N) upper-bound time including result construction.
 *
 * Problem link:
 * https://leetcode.com/problems/subsets-ii/
 */
public class SubsetsII_90 {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null)
            return result;
        int[] values = nums.clone();
        Arrays.sort(values);
        backtrack(values, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> out) {
        out.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1])
                continue;
            path.add(nums[i]);
            backtrack(nums, i + 1, path, out);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new SubsetsII_90().subsetsWithDup(new int[]{
            1,
            2,
            2
        }
        ));
    }
}
