package com.sid.leetcode.medium;

/** LeetCode 53 - Maximum Subarray. Kadane's algorithm. */
public class MaximumSubarray_53 {
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) throw new IllegalArgumentException("Array must not be empty");
        int best = nums[0], current = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(new MaximumSubarray_53().maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4})); // 6
    }
}
