package com.sid.leetcode.easy;

/**
 * LeetCode 88 - Merge Sorted Array
 *
 * Problem definition:
 * Merge two sorted integer arrays into the first array in non-decreasing order.
 *
 * Input:
 * nums1 with capacity for m+n values and its first m values valid, plus a sorted array nums2 containing n values.
 *
 * Expected output:
 * Modify nums1 in place to contain all m+n values in sorted order.
 *
 * Rules and constraints:
 * The first array has enough trailing capacity to hold nums2. Values after the first m positions in nums1 are placeholders and should not be treated as input data.
 *
 * Example:
 * nums1 = [1, 2, 3, 0, 0, 0], m = 3; nums2 = [2, 5, 6], n = 3
 * nums1 becomes [1, 2, 2, 3, 5, 6].
 *
 * Solution overview:
 * Merge from the end so that unprocessed values in nums1 are not overwritten. O(M+N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/merge-sorted-array/
 */
public class MergeSortedArray_88 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if (nums1 == null || nums2 == null || m < 0 || n < 0 || m + n > nums1.length || n > nums2.length)
            throw new IllegalArgumentException("Invalid array sizes");
        int i = m - 1, j = n - 1, write = m + n - 1;
        while (j >= 0)
            nums1[write--] = (i >= 0 && nums1[i] > nums2[j]) ? nums1[i--] : nums2[j--];
    }

    public static void main(String[] args) {
        int[] a = {
            1,
            2,
            3,
            0,
            0,
            0
        };
        new MergeSortedArray_88().merge(a, 3, new int[]{
            2,
            5,
            6
        }, 3);
        System.out.println(java.util.Arrays.toString(a));
    }
}
