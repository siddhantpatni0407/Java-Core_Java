package com.sid.leetcode.medium;

/** LeetCode 74 - Search a 2D Matrix. Binary searches a row-major sorted matrix as one array. */
public class SearchA2DMatrix_74 {
    public boolean searchMatrix(int[][] matrix,int target) {
        if(matrix==null||matrix.length==0||matrix[0].length==0)return false;
        int rows=matrix.length,cols=matrix[0].length;
        for(int[] row:matrix)if(row==null||row.length!=cols)throw new IllegalArgumentException("Matrix must be rectangular");
        int left=0,right=rows*cols-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            int value=matrix[mid/cols][mid%cols];
            if(value==target)return true;
            if(value<target)left=mid+1;else right=mid-1;
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(new SearchA2DMatrix_74().searchMatrix(new int[][]{{1,3,5,7},{10,11,16,20},{23,30,34,60}},3));
    }
}
