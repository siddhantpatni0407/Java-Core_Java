package com.sid.leetcode.medium;

import java.util.Arrays;

/**
 * LeetCode 16 - 3Sum Closest.
 * Sorts the input and scans each fixed first value with two pointers.
 *
 * Time: O(N^2), Space: O(1) auxiliary space.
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
        System.out.println(new ThreeSumClosest_16()
                .threeSumClosest(new int[]{-1, 2, 1, -4}, 1)); // 2
    }
}
