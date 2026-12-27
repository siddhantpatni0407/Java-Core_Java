package com.sid.leetcode.hard;

/**
 * LeetCode 41 - First Missing Positive.
 * Places each value x in position x - 1 when x is in the range 1..N.
 * The first position that does not contain its expected value identifies
 * the smallest missing positive integer.
 *
 * Time: O(N), Space: O(1). The input array is modified.
 */
public class FirstMissingPositive_41 {

    public int firstMissingPositive(int[] nums) {
        if (nums == null) return 1;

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
            if (nums[i] != i + 1) return i + 1;
        }
        return n + 1;
    }

    public static void main(String[] args) {
        System.out.println(new FirstMissingPositive_41().firstMissingPositive(new int[]{3, 4, -1, 1})); // 2
    }
}
