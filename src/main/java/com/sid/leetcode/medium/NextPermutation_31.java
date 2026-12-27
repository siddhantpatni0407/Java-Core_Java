package com.sid.leetcode.medium;

import java.util.Arrays;

/**
 * LeetCode 31 - Next Permutation
 *
 * Problem definition:
 * Rearrange an integer array into the next lexicographically greater permutation of its values.
 *
 * Input:
 * An integer array nums representing the current permutation.
 *
 * Expected output:
 * Modify nums in place to contain its next permutation.
 *
 * Rules and constraints:
 * If the current order is already the greatest possible permutation, rearrange it into ascending order. Do not allocate another array for the transformation.
 *
 * Example:
 * nums = [1, 2, 3]
 * [1, 3, 2].
 *
 * Solution overview:
 * Find the rightmost ascending pivot, swap it with the smallest greater suffix element, then reverse the suffix. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/next-permutation/
 */
public class NextPermutation_31 {
    public void nextPermutation(int[] nums) {
        if (nums == null || nums.length < 2) {
            return;
        }
        int pivot = nums.length - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
            pivot--;
        }
        if (pivot >= 0) {
            int successor = nums.length - 1;
            while (nums[successor] <= nums[pivot]) {
                successor--;
            }
            swap(nums, pivot, successor);
        }
        reverse(nums, pivot + 1, nums.length - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left++, right--);
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {
            1,
            2,
            3
        };
        new NextPermutation_31().nextPermutation(nums);
        System.out.println(Arrays.toString(nums));
        // [1, 3, 2]
    }
}
