package com.sid.leetcode.hard;

/**
 * LeetCode 41 - First Missing Positive
 *
 * Problem definition:
 * Given an unsorted integer array, find the smallest positive integer that does not appear in the array.
 *
 * Input:
 * An unsorted integer array nums that may contain positive values, zero and negative values.
 *
 * Expected output:
 * Return the smallest missing positive integer.
 *
 * Rules and constraints:
 * The algorithm should run in O(N) time and use constant extra space. Values may be repeated or outside the relevant positive range.
 *
 * Example:
 * nums = [3, 4, -1, 1]
 * 2.
 *
 * Solution overview:
 * Place each value x in the position corresponding to x when x lies between 1 and N, then scan for the first mismatch. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/first-missing-positive/
 */
public class FirstMissingPositive_41 {
    public int firstMissingPositive(int[] nums) {
        if (nums == null)
            return 1;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int target = nums[i] - 1;
                int temp = nums[i];
                nums[i] = nums[target];
                nums[target] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1)
                return i + 1;
        }
        return n + 1;
    }

    public static void main(String[] args) {
        System.out.println(new FirstMissingPositive_41().firstMissingPositive(new int[]{
            3,
            4,
            -1,
            1
        }
        ));
        // 2
    }
}
