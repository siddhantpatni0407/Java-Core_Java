package com.sid.leetcode.medium;

/**
 * LeetCode 45 - Jump Game II
 *
 * Problem definition:
 * Find the minimum number of jumps needed to reach the last array position when each value limits the maximum forward jump length.
 *
 * Input:
 * A non-empty array nums where nums[i] is the maximum distance that can be jumped forward from index i.
 *
 * Expected output:
 * Return the minimum number of jumps required to reach the final index.
 *
 * Rules and constraints:
 * The original challenge guarantees the final index is reachable. A single-element array needs zero jumps.
 *
 * Example:
 * nums = [2, 3, 1, 1, 4]
 * 2, for example 0 -> 1 -> 4.
 *
 * Solution overview:
 * Greedily track the farthest reachable index within the current jump range and increase the jump count when the range ends. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/jump-game-ii/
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
            if (i > farthest)
                return -1;
            // Defensive handling for unreachable input.
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                if (farthest == currentEnd)
                    return -1;
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= nums.length - 1)
                    break;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        System.out.println(new JumpGameII_45().jump(new int[]{
            2,
            3,
            1,
            1,
            4
        }
        ));
        // 2
    }
}
