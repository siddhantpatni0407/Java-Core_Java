package com.sid.leetcode.medium;

/**
 * LeetCode 80 - Remove Duplicates from Sorted Array II
 *
 * Problem definition:
 * Modify a sorted array in place so each distinct value appears no more than twice.
 *
 * Input:
 * A non-decreasing integer array nums.
 *
 * Expected output:
 * Return k, the logical length after removal, with the retained values in the first k positions.
 *
 * Rules and constraints:
 * The relative order of retained values must stay sorted. Use constant extra space; array elements after the first k positions do not matter.
 *
 * Example:
 * nums = [1, 1, 1, 2, 2, 3]
 * Return 5 and leave the first five values as [1, 1, 2, 2, 3].
 *
 * Solution overview:
 * Use a write pointer and allow a value when fewer than two items have been written or it differs from the value two positions earlier. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
 */
public class RemoveDuplicatesFromSortedArrayII_80 {
    public int removeDuplicates(int[] nums) {
        if (nums == null)
            return 0;
        int write = 0;
        for (int value : nums) {
            if (write < 2 || value != nums[write - 2])
                nums[write++] = value;
        }
        return write;
    }

    public static void main(String[] args) {
        int[] a = {
            1,
            1,
            1,
            2,
            2,
            3
        };
        System.out.println(new RemoveDuplicatesFromSortedArrayII_80().removeDuplicates(a));
        // 5
    }
}
