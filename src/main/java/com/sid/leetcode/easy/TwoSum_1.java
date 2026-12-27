package com.sid.leetcode.easy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1 - Two Sum
 *
 * Problem definition:
 * Given an integer array and a target, identify two different array elements whose values sum to the target.
 *
 * Input:
 * An integer array nums and an integer target.
 *
 * Expected output:
 * Return the two zero-based indices of the selected elements.
 *
 * Rules and constraints:
 * The same index cannot be used twice. Exactly one valid pair is guaranteed; return indices rather than values.
 *
 * Example:
 * nums = [2, 7, 11, 15], target = 9
 * [0, 1]. The values at these positions add up to 9.
 *
 * Solution overview:
 * Use a hash map to look up each value's complement in one pass. Expected O(N) time and O(N) space.
 *
 * Problem link:
 * https://leetcode.com/problems/two-sum/
 */
public class TwoSum_1 {
    /**
     * Finds indices of two numbers that add up to the target.
     *
     * @param nums   the input array of integers
     * @param target the target sum
     * @return an array containing the indices of the two numbers
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> foundSet = new HashMap<>();
        int[] returns = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int now = nums[i];
            Integer lookingfor = target - now;
            if (foundSet.containsKey(lookingfor)) {
                returns[0] = foundSet.get(lookingfor);
                returns[1] = i;
                return returns;
            } else {
                foundSet.put(now, i);
            }
        }
        return returns;
    }

    public static void main(String[] args) {
        TwoSum_1 ts = new TwoSum_1();
        int[][] testCases = {
            {
                2,
                7,
                11,
                15
            },
            {
                1, 2, 3
            },
            {
                3, 3
            },
            {
                0, 4, 3, 0
            }
        };
        int[] targets = {
            9,
            5,
            6,
            0
        };
        for (int i = 0; i < testCases.length; i++) {
            try {
                int[] result = ts.twoSum(testCases[i], targets[i]);
                System.out.println("Input: " + Arrays.toString(testCases[i]) + ", Target: " + targets[i] + " → Output: " + Arrays.toString(result));
            } catch (IllegalArgumentException e) {
                System.out.println("Input: " + Arrays.toString(testCases[i]) + ", Target: " + targets[i] + " → " + e.getMessage());
            }
        }
    }
}
