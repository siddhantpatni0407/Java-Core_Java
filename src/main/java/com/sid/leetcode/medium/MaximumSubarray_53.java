package com.sid.leetcode.medium;

/**
 * LeetCode 53 - Maximum Subarray
 *
 * Problem definition:
 * Find a non-empty contiguous subarray whose elements have the greatest possible sum.
 *
 * Input:
 * An integer array nums.
 *
 * Expected output:
 * Return the maximum sum among all non-empty contiguous subarrays.
 *
 * Rules and constraints:
 * The chosen subarray must contain at least one element. Values may be negative, so an all-negative input returns its largest element.
 *
 * Example:
 * nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * 6, from the subarray [4, -1, 2, 1].
 *
 * Solution overview:
 * Use Kadane's algorithm, deciding at each position whether to extend the previous subarray or start a new one. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/maximum-subarray/
 */
public class MaximumSubarray_53 {
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0)
            throw new IllegalArgumentException("Array must not be empty");
        int best = nums[0], current = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(new MaximumSubarray_53().maxSubArray(new int[]{
            -2,
            1,
            -3,
            4,
            -1,
            2,
            1,
            -5,
            4
        }
        ));
        // 6
    }
}
