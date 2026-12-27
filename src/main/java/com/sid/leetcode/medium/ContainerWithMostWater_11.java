package com.sid.leetcode.medium;

/**
 * LeetCode 11 - Container With Most Water.
 * Two pointers start at the widest container and move the pointer at
 * the shorter wall, since moving the taller wall cannot improve the area.
 *
 * Time: O(N), Space: O(1).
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
        System.out.println(new ContainerWithMostWater_11()
                .maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7})); // 49
    }
}
