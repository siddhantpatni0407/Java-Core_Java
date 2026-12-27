package com.sid.leetcode.easy;

/** LeetCode 88 - Merge Sorted Array. Merges backward to avoid overwriting nums1 values. */
public class MergeSortedArray_88 {
    public void merge(int[] nums1,int m,int[] nums2,int n) {
        if(nums1==null||nums2==null||m<0||n<0||m+n>nums1.length||n>nums2.length)
            throw new IllegalArgumentException("Invalid array sizes");
        int i=m-1,j=n-1,write=m+n-1;
        while(j>=0)nums1[write--]=(i>=0&&nums1[i]>nums2[j])?nums1[i--]:nums2[j--];
    }
    public static void main(String[] args) {
        int[] a={1,2,3,0,0,0};new MergeSortedArray_88().merge(a,3,new int[]{2,5,6},3);
        System.out.println(java.util.Arrays.toString(a));
    }
}
