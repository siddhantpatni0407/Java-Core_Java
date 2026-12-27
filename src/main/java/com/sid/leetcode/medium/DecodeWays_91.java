package com.sid.leetcode.medium;

/** LeetCode 91 - Decode Ways. DP counts valid one-digit and two-digit decodings. */
public class DecodeWays_91 {
    public int numDecodings(String s) {
        if(s==null||s.isEmpty())return 0;
        int n=s.length();
        if(s.charAt(0)=='0')return 0;
        int previousTwo=1,previousOne=1;
        for(int i=1;i<n;i++){
            int current=0;
            char ch=s.charAt(i);
            if(ch>='1'&&ch<='9')current+=previousOne;
            int pair=(s.charAt(i-1)-'0')*10+(ch-'0');
            if(pair>=10&&pair<=26)current+=previousTwo;
            if(current==0)return 0;
            previousTwo=previousOne;previousOne=current;
        }
        return previousOne;
    }
    public static void main(String[] args) {
        System.out.println(new DecodeWays_91().numDecodings("226")); // 3
    }
}
