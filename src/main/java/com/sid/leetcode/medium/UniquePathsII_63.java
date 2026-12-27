package com.sid.leetcode.medium;

/** LeetCode 63 - Unique Paths II. Dynamic programming with blocked cells. */
public class UniquePathsII_63 {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if(obstacleGrid==null||obstacleGrid.length==0||obstacleGrid[0].length==0) return 0;
        int rows=obstacleGrid.length, cols=obstacleGrid[0].length;
        long[] dp=new long[cols];
        dp[0]=obstacleGrid[0][0]==1?0:1;
        for(int r=0;r<rows;r++){
            if(obstacleGrid[r]==null||obstacleGrid[r].length!=cols) throw new IllegalArgumentException("Grid must be rectangular");
            for(int c=0;c<cols;c++){
                if(obstacleGrid[r][c]==1) dp[c]=0;
                else if(c>0) dp[c]+=dp[c-1];
            }
        }
        return Math.toIntExact(dp[cols-1]);
    }
    public static void main(String[] args) {
        System.out.println(new UniquePathsII_63().uniquePathsWithObstacles(new int[][]{{0,0,0},{0,1,0},{0,0,0}})); // 2
    }
}
