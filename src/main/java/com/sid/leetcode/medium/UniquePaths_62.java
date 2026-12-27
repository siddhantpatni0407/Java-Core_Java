package com.sid.leetcode.medium;

/** LeetCode 62 - Unique Paths. One-dimensional dynamic programming. */
public class UniquePaths_62 {
    public int uniquePaths(int m,int n) {
        if(m<=0||n<=0) return 0;
        long[] dp=new long[n];
        java.util.Arrays.fill(dp,1);
        for(int row=1;row<m;row++)
            for(int col=1;col<n;col++) dp[col]+=dp[col-1];
        return Math.toIntExact(dp[n-1]);
    }
    public static void main(String[] args) {
        System.out.println(new UniquePaths_62().uniquePaths(3,7)); // 28
    }
}
