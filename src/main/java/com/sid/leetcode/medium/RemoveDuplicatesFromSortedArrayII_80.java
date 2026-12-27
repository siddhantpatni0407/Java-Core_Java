package com.sid.leetcode.medium;

/** LeetCode 80 - Remove Duplicates from Sorted Array II. Keeps at most two copies. */
public class RemoveDuplicatesFromSortedArrayII_80 {
    public int removeDuplicates(int[] nums) {
        if(nums==null)return 0;
        int write=0;
        for(int value:nums){
            if(write<2||value!=nums[write-2])nums[write++]=value;
        }
        return write;
    }
    public static void main(String[] args) {
        int[] a={1,1,1,2,2,3};
        System.out.println(new RemoveDuplicatesFromSortedArrayII_80().removeDuplicates(a)); // 5
    }
}
