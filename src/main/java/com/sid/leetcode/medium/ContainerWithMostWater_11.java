package com.sid.leetcode.medium;

/**
 * LeetCode 11 - Container With Most Water
 *
 * Problem definition:
 * Given vertical lines represented by an array of heights, choose two lines and the horizontal axis to form a container that holds as much water as possible.
 *
 * Input:
 * An array height where height[i] is the height of the vertical line at position i.
 *
 * Expected output:
 * Return the maximum water area that can be contained by two lines.
 *
 * Rules and constraints:
 * Choose two distinct indices. The container height is the shorter selected line and its width is the distance between the indices.
 *
 * Example:
 * height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
 * 49.
 *
 * Solution overview:
 * Use two pointers and move the shorter boundary inward after evaluating the current area. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/container-with-most-water/
 */
public class ContainerWithMostWater_11 {
    public int maxArea(int[] height) {
        if (height == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        int left = 0;
        int right = height.length - 1;
        int maximumArea = 0;
        while (left < right) {
            int width = right - left;
            int area = Math.min(height[left], height[right]) * width;
            maximumArea = Math.max(maximumArea, area);
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maximumArea;
    }

    public static void main(String[] args) {
        System.out.println(new ContainerWithMostWater_11().maxArea(new int[]{
            1,
            8,
            6,
            2,
            5,
            4,
            8,
            3,
            7
        }
        ));
        // 49
    }
}
