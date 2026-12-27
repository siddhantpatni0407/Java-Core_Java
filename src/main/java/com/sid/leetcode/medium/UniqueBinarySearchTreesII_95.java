package com.sid.leetcode.medium;
import java.util.ArrayList;
import java.util.List;

/** LeetCode 95 - Unique Binary Search Trees II. Recursively combines all left and right BSTs. */
public class UniqueBinarySearchTreesII_95 {
    public List<TreeNode> generateTrees(int n) {
        if(n<=0)return new ArrayList<>();
        return build(1,n);
    }
    private List<TreeNode> build(int low,int high) {
        List<TreeNode> result=new ArrayList<>();
        if(low>high){result.add(null);return result;}
        for(int root=low;root<=high;root++){
            List<TreeNode> leftTrees=build(low,root-1);
            List<TreeNode> rightTrees=build(root+1,high);
            for(TreeNode left:leftTrees)for(TreeNode right:rightTrees)
                result.add(new TreeNode(root,cloneTree(left),cloneTree(right)));
        }
        return result;
    }
    private TreeNode cloneTree(TreeNode node) {
        if(node==null)return null;
        return new TreeNode(node.val,cloneTree(node.left),cloneTree(node.right));
    }
    public static class TreeNode {
        public int val;public TreeNode left,right;
        public TreeNode(){}public TreeNode(int val){this.val=val;}
        public TreeNode(int val,TreeNode left,TreeNode right){this.val=val;this.left=left;this.right=right;}
    }
    public static void main(String[] args) {
        System.out.println(new UniqueBinarySearchTreesII_95().generateTrees(3).size()); // 5
    }
}
