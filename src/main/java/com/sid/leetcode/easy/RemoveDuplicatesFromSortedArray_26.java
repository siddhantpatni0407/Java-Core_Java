package com.sid.leetcode.easy;

/**
 * LeetCode 26 - Remove Duplicates from Sorted Array.
 * Overwrites the input array so that each distinct sorted value appears once.
 *
 * Time: O(N), Space: O(1).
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
        int[] nums = {1, 1, 2};
        int length = new RemoveDuplicatesFromSortedArray_26().removeDuplicates(nums);
        System.out.println("Length: " + length); // 2
        for (int i = 0; i < length; i++) System.out.print(nums[i] + " ");
    }
}
