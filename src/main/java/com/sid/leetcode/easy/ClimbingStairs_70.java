package com.sid.leetcode.easy;

/** LeetCode 70 - Climbing Stairs. Fibonacci-style rolling dynamic programming. */
public class ClimbingStairs_70 {
    public int climbStairs(int n) {
        if(n<0) return 0;
        if(n<=2) return n==0?1:n;
        long one=2,two=1;
        for(int step=3;step<=n;step++){long next=one+two;two=one;one=next;}
        return Math.toIntExact(one);
    }
    public static void main(String[] args) {
        System.out.println(new ClimbingStairs_70().climbStairs(5)); // 8
    }
}
