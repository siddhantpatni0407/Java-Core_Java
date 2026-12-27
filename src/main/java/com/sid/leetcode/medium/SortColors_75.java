package com.sid.leetcode.medium;

/**
 * LeetCode 75 - Sort Colors
 *
 * Problem definition:
 * Sort an array containing only the values 0, 1 and 2 so that equal colors are adjacent and ordered.
 *
 * Input:
 * An integer array nums containing only 0, 1 and 2.
 *
 * Expected output:
 * Rearrange nums in place so all 0s come first, then 1s, then 2s.
 *
 * Rules and constraints:
 * The solution should use a single pass and constant extra space. The numeric order 0, 1, 2 represents the required color order.
 *
 * Example:
 * nums = [2, 0, 2, 1, 1, 0]
 * [0, 0, 1, 1, 2, 2].
 *
 * Solution overview:
 * Use the Dutch national flag algorithm with low, current and high pointers. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/sort-colors/
 */
public class SortColors_75 {
    public void sortColors(int[] nums) {
        if (nums == null)
            return;
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0)
                swap(nums, low++, mid++);
            else if (nums[mid] == 1)
                mid++;
            else if (nums[mid] == 2)
                swap(nums, mid, high--);
            else throw new IllegalArgumentException("Values must be 0, 1 or 2");
        }
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    public static void main(String[] args) {
        int[] a = {
            2,
            0,
            2,
            1,
            1,
            0
        };
        new SortColors_75().sortColors(a);
        System.out.println(java.util.Arrays.toString(a));
    }
}
