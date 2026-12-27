package com.sid.leetcode.hard;

/** LeetCode 84 - Largest Rectangle in Histogram. Monotonic increasing index stack. */
public class LargestRectangleInHistogram_84 {
    public int largestRectangleArea(int[] heights) {
        if(heights==null)return 0;
        int n=heights.length,max=0;
        int[] stack=new int[n+1];
        int top=-1;
        for(int i=0;i<=n;i++){
            int current=i==n?0:heights[i];
            while(top>=0&&heights[stack[top]]>current){
                int height=heights[stack[top--]];
                int left=top<0?0:stack[top]+1;
                max=Math.max(max,height*(i-left));
            }
            stack[++top]=i;
        }
        return max;
    }
    public static void main(String[] args) {
        System.out.println(new LargestRectangleInHistogram_84().largestRectangleArea(new int[]{2,1,5,6,2,3})); // 10
    }
}
