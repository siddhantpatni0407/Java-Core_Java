package com.sid.leetcode.medium;

/**
 * LeetCode 33 - Search in Rotated Sorted Array
 *
 * Problem definition:
 * Search for a target in an ascending array that has been rotated at an unknown pivot.
 *
 * Input:
 * A rotated sorted array nums with distinct values and an integer target.
 *
 * Expected output:
 * Return the target's index, or -1 when it is absent.
 *
 * Rules and constraints:
 * Values are distinct. The solution should run in logarithmic time by determining which half remains sorted at each step.
 *
 * Example:
 * nums = [4, 5, 6, 7, 0, 1, 2], target = 0
 * 4.
 *
 * Solution overview:
 * Use modified binary search to identify the sorted half and narrow the search interval. O(log N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/search-in-rotated-sorted-array/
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
        System.out.println(new SearchInRotatedSortedArray_33().search(new int[]{
            4,
            5,
            6,
            7,
            0,
            1,
            2
        }, 0));
        // 4
    }
}
