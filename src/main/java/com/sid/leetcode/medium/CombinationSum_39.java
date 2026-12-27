package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 39 - Combination Sum
 *
 * Problem definition:
 * Find all unique combinations of candidate numbers that add up to a target value.
 *
 * Input:
 * An array candidates of distinct positive integers and a positive integer target.
 *
 * Expected output:
 * Return every unique combination whose values sum exactly to target.
 *
 * Rules and constraints:
 * A candidate may be selected repeatedly. Different orderings of the same selected values represent the same combination and must not be repeated.
 *
 * Example:
 * candidates = [2, 3, 6, 7], target = 7
 * [[2, 2, 3], [7]].
 *
 * Solution overview:
 * Use backtracking with a starting index so candidates can be reused without generating permutations of the same combination. Output-sensitive exponential search.
 *
 * Problem link:
 * https://leetcode.com/problems/combination-sum/
 */
public class CombinationSum_39 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (candidates == null)
            return result;
        if (target < 0)
            return result;
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        for (int candidate : sorted) {
            if (candidate <= 0)
                throw new IllegalArgumentException("Candidates must be positive");
        }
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
            backtrack(candidates, remaining - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new CombinationSum_39().combinationSum(new int[]{
            2,
            3,
            6,
            7
        }, 7));
    }
}
