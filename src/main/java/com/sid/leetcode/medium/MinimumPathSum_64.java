package com.sid.leetcode.medium;

/** LeetCode 64 - Minimum Path Sum. One-dimensional dynamic programming. */
public class MinimumPathSum_64 {
    public int minPathSum(int[][] grid) {
        if(grid==null||grid.length==0||grid[0].length==0) return 0;
        int rows=grid.length,cols=grid[0].length;
        long[] dp=new long[cols];
        java.util.Arrays.fill(dp,Long.MAX_VALUE);
        dp[0]=0;
        for(int r=0;r<rows;r++){
            if(grid[r]==null||grid[r].length!=cols) throw new IllegalArgumentException("Grid must be rectangular");
            for(int c=0;c<cols;c++){
                if(c>0) dp[c]=Math.min(dp[c],dp[c-1]);
                dp[c]+=grid[r][c];
            }
        }
        return Math.toIntExact(dp[cols-1]);
    }
    public static void main(String[] args) {
        System.out.println(new MinimumPathSum_64().minPathSum(new int[][]{{1,3,1},{1,5,1},{4,2,1}})); // 7
    }
}
