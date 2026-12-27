package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.List;

/** LeetCode 78 - Subsets. Backtracking generates every include/exclude combination. */
public class Subsets_78 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        if(nums==null)return result;
        backtrack(nums,0,new ArrayList<>(),result);
        return result;
    }
    private void backtrack(int[] nums,int index,List<Integer> path,List<List<Integer>> out) {
        out.add(new ArrayList<>(path));
        for(int i=index;i<nums.length;i++){
            path.add(nums[i]);backtrack(nums,i+1,path,out);path.remove(path.size()-1);
        }
    }
    public static void main(String[] args) {System.out.println(new Subsets_78().subsets(new int[]{1,2,3}));}
}
