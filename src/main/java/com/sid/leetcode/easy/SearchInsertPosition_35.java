package com.sid.leetcode.easy;

/**
 * LeetCode 35 - Search Insert Position
 *
 * Problem definition:
 * Find the position of a target in a sorted array, or the position where it should be inserted to preserve order.
 *
 * Input:
 * A sorted array nums of distinct integers and an integer target.
 *
 * Expected output:
 * Return the target's index if found; otherwise return its insertion index.
 *
 * Rules and constraints:
 * The insertion point is the first index whose value is not smaller than target. The array may be empty.
 *
 * Example:
 * nums = [1, 3, 5, 6], target = 2
 * 1.
 *
 * Solution overview:
 * Use lower-bound binary search to find the first value greater than or equal to target. O(log N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/search-insert-position/
 */
public class SearchInsertPosition_35 {
    public int searchInsert(int[] nums, int target) {
        if (nums == null) {
            return 0;
        }
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        System.out.println(new SearchInsertPosition_35().searchInsert(new int[]{
            1,
            3,
            5,
            6
        }, 5));
        // 2
        System.out.println(new SearchInsertPosition_35().searchInsert(new int[]{
            1,
            3,
            5,
            6
        }, 2));
        // 1
    }
}
