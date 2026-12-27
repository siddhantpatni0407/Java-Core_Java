package com.sid.leetcode.medium;

/** LeetCode 75 - Sort Colors. Dutch national flag three-pointer algorithm. */
public class SortColors_75 {
    public void sortColors(int[] nums) {
        if(nums==null)return;
        int low=0,mid=0,high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0)swap(nums,low++,mid++);
            else if(nums[mid]==1)mid++;
            else if(nums[mid]==2)swap(nums,mid,high--);
            else throw new IllegalArgumentException("Values must be 0, 1 or 2");
        }
    }
    private void swap(int[] a,int i,int j){int t=a[i];a[i]=a[j];a[j]=t;}
    public static void main(String[] args) {
        int[] a={2,0,2,1,1,0};new SortColors_75().sortColors(a);System.out.println(java.util.Arrays.toString(a));
    }
}
