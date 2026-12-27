package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 46 - Permutations
 *
 * Problem definition:
 * Generate every possible ordering of the values in an array of distinct integers.
 *
 * Input:
 * An array nums containing distinct integers.
 *
 * Expected output:
 * Return all permutations in any order.
 *
 * Rules and constraints:
 * Each permutation must contain every input value exactly once. An empty input has one empty permutation.
 *
 * Example:
 * nums = [1, 2, 3]
 * Six permutations, including [1, 2, 3] and [3, 2, 1].
 *
 * Solution overview:
 * Use backtracking with a used-position array. O(N * N!) time to construct all permutations and O(N) auxiliary recursion space, excluding results.
 *
 * Problem link:
 * https://leetcode.com/problems/permutations/
 */
public class Permutations_46 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null)
            return result;
        boolean[] used = new boolean[nums.length];
        backtrack(nums, used, new ArrayList<>(), result);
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
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(new Permutations_46().permute(new int[]{
            1,
            2,
            3
        }
        ));
    }
}
