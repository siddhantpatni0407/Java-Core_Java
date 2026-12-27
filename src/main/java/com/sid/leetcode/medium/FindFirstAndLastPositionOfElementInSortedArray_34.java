package com.sid.leetcode.medium;

import java.util.Arrays;

/**
 * LeetCode 34 - Find First and Last Position of Element in Sorted Array
 *
 * Problem definition:
 * Find the first and last positions of a target value in a non-decreasing sorted integer array.
 *
 * Input:
 * A sorted integer array nums and an integer target.
 *
 * Expected output:
 * Return a two-element array containing the first and last target indices, or [-1, -1] when absent.
 *
 * Rules and constraints:
 * The required solution should use logarithmic time. If the target occurs once, both returned positions are equal.
 *
 * Example:
 * nums = [5, 7, 7, 8, 8, 10], target = 8
 * [3, 4].
 *
 * Solution overview:
 * Run two binary searches: one for the lower bound and one for the first position greater than target. O(log N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 */
public class FindFirstAndLastPositionOfElementInSortedArray_34 {
    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (nums == null || first == nums.length || nums[first] != target) {
            return new int[]{
                -1,
                -1
            };
        }
        int afterLast = upperBound(nums, target);
        return new int[]{
            first,
            afterLast - 1
        };
    }

    private int lowerBound(int[] nums, int target) {
        if (nums == null)
            return 0;
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target)
                left = mid + 1;
            else right = mid;
        }
        return left;
    }

    private int upperBound(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target)
                left = mid + 1;
            else right = mid;
        }
        return left;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(new FindFirstAndLastPositionOfElementInSortedArray_34().searchRange(new int[]{
            5,
            7,
            7,
            8,
            8,
            10
        }, 8)));
        // [3, 4]
    }
}
