package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 78 - Subsets
 *
 * Problem definition:
 * Generate the power set containing every possible subset of an array of distinct integers.
 *
 * Input:
 * An array nums containing distinct integers.
 *
 * Expected output:
 * Return every subset, including the empty subset and the complete array.
 *
 * Rules and constraints:
 * Each input value may appear zero or one time in a subset. The output order is not important; each subset must appear once.
 *
 * Example:
 * nums = [1, 2, 3]
 * [[], [1], [2], [1,2], [3], [1,3], [2,3], [1,2,3]].
 *
 * Solution overview:
 * Use backtracking to explore including or excluding each value. O(N*2^N) time including copying results and O(N) auxiliary recursion space.
 *
 * Problem link:
 * https://leetcode.com/problems/subsets/
 */
public class Subsets_78 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null)
            return result;
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int index, List<Integer> path, List<List<Integer>> out) {
        out.add(new ArrayList<>(path));
        for (int i = index; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i + 1, path, out);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new Subsets_78().subsets(new int[]{
            1,
            2,
            3
        }
        ));
    }
}
