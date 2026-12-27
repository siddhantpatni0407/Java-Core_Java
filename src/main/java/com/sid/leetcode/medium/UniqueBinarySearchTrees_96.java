package com.sid.leetcode.medium;

/** LeetCode 96 - Unique Binary Search Trees. Computes Catalan numbers by DP. */
public class UniqueBinarySearchTrees_96 {
    public int numTrees(int n) {
        if(n<0)throw new IllegalArgumentException("n cannot be negative");
        long[] dp=new long[n+1];dp[0]=1;
        for(int nodes=1;nodes<=n;nodes++)
            for(int root=1;root<=nodes;root++)
                dp[nodes]+=dp[root-1]*dp[nodes-root];
        return Math.toIntExact(dp[n]);
    }
    public static void main(String[] args) {
        System.out.println(new UniqueBinarySearchTrees_96().numTrees(3)); // 5
    }
}
