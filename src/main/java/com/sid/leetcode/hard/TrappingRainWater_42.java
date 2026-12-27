package com.sid.leetcode.hard;

/**
 * LeetCode 42 - Trapping Rain Water
 *
 * Problem definition:
 * Given bar heights representing an elevation map, calculate how much rainwater can remain trapped between the bars after rainfall.
 *
 * Input:
 * An array height where each non-negative value represents a bar's height and each bar has width one.
 *
 * Expected output:
 * Return the total trapped water units.
 *
 * Rules and constraints:
 * The water level above a position is limited by the shorter of the maximum heights to its left and right. Arrays shorter than three bars trap no water.
 *
 * Example:
 * height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 * 6.
 *
 * Solution overview:
 * Use two pointers with left and right maximum heights, processing the side with the smaller boundary. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/trapping-rain-water/
 */
public class TrappingRainWater_42 {
    public int trap(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        int left = 0;
        int right = height.length - 1;
        int leftMaximum = 0;
        int rightMaximum = 0;
        int water = 0;
        while (left < right) {
            if (height[left] <= height[right]) {
                leftMaximum = Math.max(leftMaximum, height[left]);
                water += leftMaximum - height[left];
                left++;
            } else {
                rightMaximum = Math.max(rightMaximum, height[right]);
                water += rightMaximum - height[right];
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        System.out.println(new TrappingRainWater_42().trap(new int[]{
            0,
            1,
            0,
            2,
            1,
            0,
            1,
            3,
            2,
            1,
            2,
            1
        }
        ));
        // 6
    }
}
