package com.sid.leetcode.hard;

/**
 * LeetCode 97 - Interleaving String.
 * One-dimensional DP checks whether prefixes of s1 and s2 can construct
 * each prefix of s3 while preserving the order of characters.
 *
 * Time: O(M*N), Space: O(N).
 */
public class InterleavingString_97 {
    public boolean isInterleave(String s1,String s2,String s3) {
        if(s1==null||s2==null||s3==null)return false;
        int m=s1.length(),n=s2.length();
        if(m+n!=s3.length())return false;
        boolean[] dp=new boolean[n+1];dp[0]=true;
        for(int j=1;j<=n;j++)dp[j]=dp[j-1]&&s2.charAt(j-1)==s3.charAt(j-1);
        for(int i=1;i<=m;i++){
            dp[0]=dp[0]&&s1.charAt(i-1)==s3.charAt(i-1);
            for(int j=1;j<=n;j++){
                char target=s3.charAt(i+j-1);
                dp[j]=(dp[j]&&s1.charAt(i-1)==target)||(dp[j-1]&&s2.charAt(j-1)==target);
            }
        }
        return dp[n];
    }
    public static void main(String[] args) {
        System.out.println(new InterleavingString_97().isInterleave("aabcc","dbbca","aadbbcbcac")); // true
    }
}
