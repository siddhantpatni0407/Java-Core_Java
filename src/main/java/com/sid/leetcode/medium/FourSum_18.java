package com.sid.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 18 - 4Sum
 *
 * Problem definition:
 * Find every unique group of four array values whose sum equals a target.
 *
 * Input:
 * An integer array nums and an integer target.
 *
 * Expected output:
 * Return all unique quadruplets [a, b, c, d] whose values sum to target.
 *
 * Rules and constraints:
 * A quadruplet uses four different indices. Duplicate value combinations must be removed; output order is irrelevant.
 *
 * Example:
 * nums = [1, 0, -1, 0, -2, 2], target = 0
 * [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]].
 *
 * Solution overview:
 * Sort, fix two values, then use two pointers for the remaining pair. Use long arithmetic for the sum. O(N cubed) time.
 *
 * Problem link:
 * https://leetcode.com/problems/4sum/
 */
public class FourSum_18 {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 4) {
            return result;
        }
        Arrays.sort(nums);
        int length = nums.length;
        for (int i = 0; i < length - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            for (int j = i + 1; j < length - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1])
                    continue;
                int left = j + 1;
                int right = length - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        left++;
                        right--;
                        while (left < right && nums[left] == nums[left - 1])
                            left++;
                        while (left < right && nums[right] == nums[right + 1])
                            right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(new FourSum_18().fourSum(new int[]{
            1,
            0,
            -1,
            0,
            -2,
            2
        }, 0));
    }
}
