package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 40 - Combination Sum II
 *
 * Problem definition:
 * Find all unique combinations from a candidate array that sum to a target, where each array element can be used at most once.
 *
 * Input:
 * An integer array candidates, which may contain duplicates, and an integer target.
 *
 * Expected output:
 * Return the unique value combinations whose sum equals target.
 *
 * Rules and constraints:
 * Each occurrence in candidates can be used once. Duplicate values may exist in the input, but identical combinations must appear only once in the result.
 *
 * Example:
 * candidates = [10, 1, 2, 7, 6, 1, 5], target = 8
 * [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]].
 *
 * Solution overview:
 * Sort the input and backtrack using the next index; skip equal values at the same recursion depth. Output-sensitive exponential search.
 *
 * Problem link:
 * https://leetcode.com/problems/combination-sum-ii/
 */
public class CombinationSumII_40 {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (candidates == null)
            return result;
        if (target < 0)
            return result;
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        backtrack(sorted, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int start, List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= remaining; i++) {
            if (i > start && candidates[i] == candidates[i - 1])
                continue;
            current.add(candidates[i]);
            backtrack(candidates, remaining - candidates[i], i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new CombinationSumII_40().combinationSum2(new int[]{
            10,
            1,
            2,
            7,
            6,
            1,
            5
        }, 8));
    }
}
