package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 90 - Subsets II. Sorts then skips equal values at the same depth. */
public class SubsetsII_90 {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        if(nums==null)return result;
        int[] values=nums.clone();Arrays.sort(values);
        backtrack(values,0,new ArrayList<>(),result);
        return result;
    }
    private void backtrack(int[] nums,int start,List<Integer> path,List<List<Integer>> out) {
        out.add(new ArrayList<>(path));
        for(int i=start;i<nums.length;i++){
            if(i>start&&nums[i]==nums[i-1])continue;
            path.add(nums[i]);backtrack(nums,i+1,path,out);path.remove(path.size()-1);
        }
    }
    public static void main(String[] args) {
        System.out.println(new SubsetsII_90().subsetsWithDup(new int[]{1,2,2}));
    }
}
