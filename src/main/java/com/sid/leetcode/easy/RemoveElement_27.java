package com.sid.leetcode.easy;

/**
 * LeetCode 27 - Remove Element
 *
 * Problem definition:
 * Remove every occurrence of a specified value from an integer array in place.
 *
 * Input:
 * An integer array nums and a value val to remove.
 *
 * Expected output:
 * Return k, the number of values not equal to val, with those values stored in the first k positions.
 *
 * Rules and constraints:
 * The order of retained elements may be changed. Values beyond the returned length are ignored, and only constant extra space is allowed.
 *
 * Example:
 * nums = [3, 2, 2, 3], val = 3
 * Return 2; the first two array positions contain [2, 2].
 *
 * Solution overview:
 * Compact values that do not equal val using a write pointer. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/remove-element/
 */
public class RemoveElement_27 {
    public int removeElement(int[] nums, int val) {
        if (nums == null) {
            return 0;
        }
        int write = 0;
        for (int value : nums) {
            if (value != val) {
                nums[write++] = value;
            }
        }
        return write;
    }

    public static void main(String[] args) {
        int[] nums = {
            3,
            2,
            2,
            3
        };
        int length = new RemoveElement_27().removeElement(nums, 3);
        System.out.println("Length: " + length);
        // 2
    }
}
