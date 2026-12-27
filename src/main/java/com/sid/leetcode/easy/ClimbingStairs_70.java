package com.sid.leetcode.easy;

/**
 * LeetCode 70 - Climbing Stairs
 *
 * Problem definition:
 * Count the different ways to reach the top of a staircase containing n steps when each move can climb either one or two steps.
 *
 * Input:
 * A non-negative integer n representing the number of steps.
 *
 * Expected output:
 * Return the number of distinct sequences of one-step and two-step moves that reach exactly step n.
 *
 * Rules and constraints:
 * The order of moves matters. Reaching step n requires combining the counts for the previous one-step and two-step positions.
 *
 * Example:
 * n = 5
 * 8.
 *
 * Solution overview:
 * Use rolling dynamic programming based on the Fibonacci recurrence. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/climbing-stairs/
 */
public class ClimbingStairs_70 {
    public int climbStairs(int n) {
        if (n < 0)
            return 0;
        if (n <= 2)
            return n == 0 ? 1 : n;
        long one = 2, two = 1;
        for (int step = 3; step <= n; step++) {
            long next = one + two;
            two = one;
            one = next;
        }
        return Math.toIntExact(one);
    }

    public static void main(String[] args) {
        System.out.println(new ClimbingStairs_70().climbStairs(5));
        // 8
    }
}
