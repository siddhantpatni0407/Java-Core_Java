package com.sid.leetcode.medium;

import java.util.Arrays;

/**
 * LeetCode 34 - Find First and Last Position of Element in Sorted Array.
 * Two binary searches locate the first value >= target and the first value > target.
 *
 * Time: O(log N), Space: O(1).
 */
public class FindFirstAndLastPositionOfElementInSortedArray_34 {

    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (nums == null || first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }
        int afterLast = upperBound(nums, target);
        return new int[]{first, afterLast - 1};
    }

    private int lowerBound(int[] nums, int target) {
        if (nums == null) return 0;
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) left = mid + 1;
            else right = mid;
        }
        return left;
    }

    private int upperBound(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) left = mid + 1;
            else right = mid;
        }
        return left;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(new FindFirstAndLastPositionOfElementInSortedArray_34()
                .searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8))); // [3, 4]
    }
}
