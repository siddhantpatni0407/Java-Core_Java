package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 47 - Permutations II
 *
 * Problem definition:
 * Generate all distinct permutations of an integer array that may contain duplicate values.
 *
 * Input:
 * An integer array nums that may contain repeated values.
 *
 * Expected output:
 * Return each unique permutation exactly once, in any order.
 *
 * Rules and constraints:
 * Repeated input values must not create duplicate output permutations. An empty input produces one empty permutation.
 *
 * Example:
 * nums = [1, 1, 2]
 * [[1, 1, 2], [1, 2, 1], [2, 1, 1]].
 *
 * Solution overview:
 * Sort the input and skip a duplicate when its previous equal value has not been used in the current recursion branch. Output-sensitive factorial search.
 *
 * Problem link:
 * https://leetcode.com/problems/permutations-ii/
 */
public class PermutationsII_47 {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null)
            return result;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        boolean[] used = new boolean[sorted.length];
        backtrack(sorted, used, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i])
                continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])
                continue;
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(new PermutationsII_47().permuteUnique(new int[]{
            1,
            1,
            2
        }
        ));
    }
}
