package com.sid.leetcode.easy;

/**
 * LeetCode 26 - Remove Duplicates from Sorted Array
 *
 * Problem definition:
 * Modify a sorted integer array in place so each distinct value appears only once.
 *
 * Input:
 * A non-decreasing integer array nums.
 *
 * Expected output:
 * Return k, the number of distinct values, and place those values in the first k positions of nums.
 *
 * Rules and constraints:
 * Use constant extra space. Values after the first k positions do not matter; the order of the retained values must remain sorted.
 *
 * Example:
 * nums = [1, 1, 2]
 * Return 2 and modify nums so its first two values are [1, 2].
 *
 * Solution overview:
 * Use a write pointer for the next unique position while scanning once. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 */
public class RemoveDuplicatesFromSortedArray_26 {
    public int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        // 'write' is the next position for a newly discovered value.
        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) {
                nums[write++] = nums[read];
            }
        }
        return write;
    }

    public static void main(String[] args) {
        int[] nums = {
            1,
            1,
            2
        };
        int length = new RemoveDuplicatesFromSortedArray_26().removeDuplicates(nums);
        System.out.println("Length: " + length);
        // 2
        for (int i = 0; i < length; i++)
            System.out.print(nums[i] + " ");
    }
}
