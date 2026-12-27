package com.sid.leetcode.medium;

/** LeetCode 55 - Jump Game. Greedily tracks the furthest reachable index. */
public class JumpGame_55 {
    public boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0) return false;
        int farthest = 0;
        for (int i = 0; i < nums.length && i <= farthest; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) return true;
        }
        return nums.length == 1;
    }
    public static void main(String[] args) {
        System.out.println(new JumpGame_55().canJump(new int[]{2,3,1,1,4})); // true
    }
}
