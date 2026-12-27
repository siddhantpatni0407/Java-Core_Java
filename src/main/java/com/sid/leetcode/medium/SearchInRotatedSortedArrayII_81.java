package com.sid.leetcode.medium;

/** LeetCode 81 - Search in Rotated Sorted Array II. Handles duplicate values. */
public class SearchInRotatedSortedArrayII_81 {
    public boolean search(int[] nums,int target) {
        if(nums==null)return false;
        int left=0,right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target)return true;
            if(nums[left]==nums[mid]&&nums[mid]==nums[right]){left++;right--;continue;}
            if(nums[left]<=nums[mid]){
                if(nums[left]<=target&&target<nums[mid])right=mid-1;else left=mid+1;
            }else{
                if(nums[mid]<target&&target<=nums[right])left=mid+1;else right=mid-1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(new SearchInRotatedSortedArrayII_81().search(new int[]{2,5,6,0,0,1,2},0));
    }
}
