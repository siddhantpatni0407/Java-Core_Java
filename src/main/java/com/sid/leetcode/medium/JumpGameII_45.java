package com.sid.leetcode.medium;

/**
 * LeetCode 45 - Jump Game II.
 * Greedily tracks the furthest position reachable in the current jump
 * range and the furthest position reachable with one additional jump.
 *
 * Time: O(N), Space: O(1).
 */
public class JumpGameII_45 {

    public int jump(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }

        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            if (i > farthest) return -1; // Defensive handling for unreachable input.
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                if (farthest == currentEnd) return -1;
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= nums.length - 1) break;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        System.out.println(new JumpGameII_45().jump(new int[]{2, 3, 1, 1, 4})); // 2
    }
}
