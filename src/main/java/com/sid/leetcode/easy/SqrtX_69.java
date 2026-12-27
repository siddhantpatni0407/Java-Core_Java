package com.sid.leetcode.easy;

/** LeetCode 69 - Sqrt(x). Binary search for the floor of the square root. */
public class SqrtX_69 {
    public int mySqrt(int x) {
        if(x<0) throw new IllegalArgumentException("x must be non-negative");
        int left=0,right=Math.min(x,46340),answer=0;
        while(left<=right){
            int mid=left+(right-left)/2;
            long square=(long)mid*mid;
            if(square<=x){answer=mid;left=mid+1;}else right=mid-1;
        }
        return answer;
    }
    public static void main(String[] args) {
        System.out.println(new SqrtX_69().mySqrt(8)); // 2
    }
}
