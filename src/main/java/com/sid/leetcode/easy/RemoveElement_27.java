package com.sid.leetcode.easy;

/**
 * LeetCode 27 - Remove Element.
 * Removes all occurrences of val in-place and returns the new logical length.
 *
 * Time: O(N), Space: O(1).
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
        int[] nums = {3, 2, 2, 3};
        int length = new RemoveElement_27().removeElement(nums, 3);
        System.out.println("Length: " + length); // 2
    }
}
