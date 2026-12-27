package com.sid.leetcode.easy;

/**
 * LeetCode 35 - Search Insert Position.
 * Lower-bound binary search returns the first index whose value is >= target.
 *
 * Time: O(log N), Space: O(1).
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
        System.out.println(new SearchInsertPosition_35().searchInsert(new int[]{1, 3, 5, 6}, 5)); // 2
        System.out.println(new SearchInsertPosition_35().searchInsert(new int[]{1, 3, 5, 6}, 2)); // 1
    }
}
