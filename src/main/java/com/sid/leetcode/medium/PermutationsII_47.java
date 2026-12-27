package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 47 - Permutations II.
 * Sorts the values and skips a duplicate when its previous equal value
 * has not been selected in the current recursion branch.
 *
 * Time: O(N * N!) worst case, Space: O(N) auxiliary (excluding results).
 */
public class PermutationsII_47 {

    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null) return result;

        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        boolean[] used = new boolean[sorted.length];
        backtrack(sorted, used, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;

            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(new PermutationsII_47().permuteUnique(new int[]{1, 1, 2}));
    }
}
