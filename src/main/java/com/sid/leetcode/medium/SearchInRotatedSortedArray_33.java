package com.sid.leetcode.medium;

/**
 * LeetCode 33 - Search in Rotated Sorted Array.
 * Binary search determines which half is sorted and keeps the half
 * that can contain the target.
 *
 * Time: O(log N), Space: O(1).
 */
public class SearchInRotatedSortedArray_33 {

    public int search(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }

        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(new SearchInRotatedSortedArray_33()
                .search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0)); // 4
    }
}
