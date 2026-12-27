package com.sid.leetcode.hard;

/** LeetCode 85 - Maximal Rectangle. Converts each row into histogram heights. */
public class MaximalRectangle_85 {
    public int maximalRectangle(char[][] matrix) {
        if(matrix==null||matrix.length==0||matrix[0].length==0)return 0;
        int cols=matrix[0].length;
        int[] heights=new int[cols];
        int max=0;
        for(char[] row:matrix){
            if(row==null||row.length!=cols)throw new IllegalArgumentException("Matrix must be rectangular");
            for(int c=0;c<cols;c++)heights[c]=row[c]=='1'?heights[c]+1:0;
            max=Math.max(max,largestHistogram(heights));
        }
        return max;
    }
    private int largestHistogram(int[] heights) {
        int[] stack=new int[heights.length+1];int top=-1,max=0;
        for(int i=0;i<=heights.length;i++){
            int current=i==heights.length?0:heights[i];
            while(top>=0&&heights[stack[top]]>current){
                int height=heights[stack[top--]],left=top<0?0:stack[top]+1;
                max=Math.max(max,height*(i-left));
            }
            stack[++top]=i;
        }
        return max;
    }
    public static void main(String[] args) {
        char[][] m={{'1','0','1','0','0'},{'1','0','1','1','1'},{'1','1','1','1','1'},{'1','0','0','1','0'}};
        System.out.println(new MaximalRectangle_85().maximalRectangle(m)); // 6
    }
}
