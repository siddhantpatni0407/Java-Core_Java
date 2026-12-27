package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 77 - Combinations
 *
 * Problem definition:
 * Generate all ways to choose k distinct numbers from the range 1 through n, without considering selection order.
 *
 * Input:
 * Integers n and k.
 *
 * Expected output:
 * Return all combinations of k distinct values chosen from 1 through n.
 *
 * Rules and constraints:
 * Each value can be selected at most once. Combinations that contain the same values in a different order are not distinct; return each selection once.
 *
 * Example:
 * n = 4, k = 2
 * [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]].
 *
 * Solution overview:
 * Use backtracking with increasing candidate values to avoid generating reordered duplicates. Output-sensitive O(C(n,k)*k) work.
 *
 * Problem link:
 * https://leetcode.com/problems/combinations/
 */
public class Combinations_77 {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        if (k < 0 || n < 0)
            return result;
        backtrack(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int n, int k, List<Integer> path, List<List<Integer>> out) {
        if (path.size() == k) {
            out.add(new ArrayList<>(path));
            return;
        }
        int remaining = k - path.size();
        for (int value = start; value <= n - remaining + 1; value++) {
            path.add(value);
            backtrack(value + 1, n, k, path, out);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(new Combinations_77().combine(4, 2));
    }
}
