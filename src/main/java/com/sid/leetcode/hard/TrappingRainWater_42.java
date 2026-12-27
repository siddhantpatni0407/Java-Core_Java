package com.sid.leetcode.hard;

/**
 * LeetCode 42 - Trapping Rain Water.
 * Two pointers move inward while tracking the greatest wall seen on each
 * side. Water above the shorter side is determined by that side's maximum.
 *
 * Time: O(N), Space: O(1).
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
        System.out.println(new TrappingRainWater_42()
                .trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); // 6
    }
}
