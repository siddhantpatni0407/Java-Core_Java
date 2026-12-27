package com.sid.leetcode.hard;

/**
 * LeetCode 72 - Edit Distance.
 * Uses dynamic programming to compute insert, delete and replace operations.
 * The one-dimensional array stores the previous row and is updated in place.
 *
 * Time: O(M*N), Space: O(N).
 */
public class EditDistance_72 {
    public int minDistance(String word1,String word2) {
        if(word1==null||word2==null) throw new IllegalArgumentException("Words must not be null");
        int m=word1.length(),n=word2.length();
        int[] dp=new int[n+1];
        for(int j=0;j<=n;j++)dp[j]=j;
        for(int i=1;i<=m;i++){
            int diagonal=dp[0];dp[0]=i;
            for(int j=1;j<=n;j++){
                int old=dp[j];
                if(word1.charAt(i-1)==word2.charAt(j-1))dp[j]=diagonal;
                else dp[j]=1+Math.min(diagonal,Math.min(dp[j],dp[j-1]));
                diagonal=old;
            }
        }
        return dp[n];
    }
    public static void main(String[] args) {
        System.out.println(new EditDistance_72().minDistance("horse","ros")); // 3
    }
}
