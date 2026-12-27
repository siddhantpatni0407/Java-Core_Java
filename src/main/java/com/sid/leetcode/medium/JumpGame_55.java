package com.sid.leetcode.medium;

/**
 * LeetCode 55 - Jump Game
 *
 * Problem definition:
 * Determine whether the last position of an array can be reached when each value specifies the maximum forward jump from that position.
 *
 * Input:
 * A non-empty array nums of non-negative integers.
 *
 * Expected output:
 * Return true if the last index is reachable, otherwise false.
 *
 * Rules and constraints:
 * From index i, the next jump may move any distance from one through nums[i]. A one-element array is already at its destination.
 *
 * Example:
 * nums = [2, 3, 1, 1, 4]
 * true.
 *
 * Solution overview:
 * Greedily maintain the furthest reachable index while scanning positions that are already reachable. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/jump-game/
 */
public class JumpGame_55 {
    public boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0)
            return false;
        int farthest = 0;
        for (int i = 0; i < nums.length && i <= farthest; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1)
                return true;
        }
        return nums.length == 1;
    }

    public static void main(String[] args) {
        System.out.println(new JumpGame_55().canJump(new int[]{
            2,
            3,
            1,
            1,
            4
        }
        ));
        // true
    }
}
