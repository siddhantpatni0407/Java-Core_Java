package com.sid.leetcode.medium;

import java.util.Arrays;

/**
 * LeetCode 16 - 3Sum Closest
 *
 * Problem definition:
 * Choose three array values whose sum is closest to a supplied target.
 *
 * Input:
 * An integer array nums with at least three values and an integer target.
 *
 * Expected output:
 * Return the sum of the selected three values that has the smallest absolute difference from target.
 *
 * Rules and constraints:
 * Exactly three different indices must be selected. The problem guarantees a unique closest sum.
 *
 * Example:
 * nums = [-1, 2, 1, -4], target = 1
 * 2, from -1 + 2 + 1.
 *
 * Solution overview:
 * Sort the array and use a fixed first element with two pointers to examine candidate sums. O(N squared) time and O(1) auxiliary space.
 *
 * Problem link:
 * https://leetcode.com/problems/3sum-closest/
 */
public class ThreeSumClosest_16 {
    public int threeSumClosest(int[] nums, int target) {
        if (nums == null || nums.length < 3) {
            throw new IllegalArgumentException("At least three numbers are required");
        }
        Arrays.sort(nums);
        long closest = (long) nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                long sum = (long) nums[i] + nums[left] + nums[right];
                if (Math.abs((long) target - sum) < Math.abs((long) target - closest)) {
                    closest = sum;
                }
                if (sum == target) {
                    return target;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return Math.toIntExact(closest);
    }

    public static void main(String[] args) {
        System.out.println(new ThreeSumClosest_16().threeSumClosest(new int[]{
            -1,
            2,
            1,
            -4
        }, 1));
        // 2
    }
}
