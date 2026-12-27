package com.sid.leetcode.medium;

/**
 * LeetCode 81 - Search in Rotated Sorted Array II
 *
 * Problem definition:
 * Determine whether a target exists in an ascending array that has been rotated at an unknown pivot and may contain duplicate values.
 *
 * Input:
 * A rotated sorted integer array nums and an integer target.
 *
 * Expected output:
 * Return true if target occurs in nums, otherwise false.
 *
 * Rules and constraints:
 * Duplicate values may make the sorted half ambiguous; in that case, shrinking both search boundaries is allowed. The array may be empty.
 *
 * Example:
 * nums = [2, 5, 6, 0, 0, 1, 2], target = 0
 * true.
 *
 * Solution overview:
 * Use modified binary search and shrink equal boundary values when the sorted half cannot be identified. O(log N) average time, O(N) worst case, O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
 */
public class SearchInRotatedSortedArrayII_81 {
    public boolean search(int[] nums, int target) {
        if (nums == null)
            return false;
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target)
                return true;
            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
                continue;
            }
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid])
                    right = mid - 1;
                else left = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[right])
                    left = mid + 1;
                else right = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(new SearchInRotatedSortedArrayII_81().search(new int[]{
            2,
            5,
            6,
            0,
            0,
            1,
            2
        }, 0));
    }
}
