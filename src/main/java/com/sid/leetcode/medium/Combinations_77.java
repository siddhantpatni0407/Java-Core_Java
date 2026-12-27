package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.List;

/** LeetCode 77 - Combinations. Backtracking chooses increasing values. */
public class Combinations_77 {
    public List<List<Integer>> combine(int n,int k) {
        List<List<Integer>> result=new ArrayList<>();
        if(k<0||n<0)return result;
        backtrack(1,n,k,new ArrayList<>(),result);
        return result;
    }
    private void backtrack(int start,int n,int k,List<Integer> path,List<List<Integer>> out) {
        if(path.size()==k){out.add(new ArrayList<>(path));return;}
        int remaining=k-path.size();
        for(int value=start;value<=n-remaining+1;value++){
            path.add(value);backtrack(value+1,n,k,path,out);path.remove(path.size()-1);
        }
    }
    public static void main(String[] args) {System.out.println(new Combinations_77().combine(4,2));}
}
