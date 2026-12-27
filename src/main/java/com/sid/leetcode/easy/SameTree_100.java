package com.sid.leetcode.easy;

/** LeetCode 100 - Same Tree. Recursively compares structure and node values. */
public class SameTree_100 {
    public boolean isSameTree(TreeNode p,TreeNode q) {
        if(p==null||q==null)return p==q;
        return p.val==q.val&&isSameTree(p.left,q.left)&&isSameTree(p.right,q.right);
    }
    public static class TreeNode {
        public int val;public TreeNode left,right;
        public TreeNode(){}public TreeNode(int val){this.val=val;}
        public TreeNode(int val,TreeNode left,TreeNode right){this.val=val;this.left=left;this.right=right;}
    }
    public static void main(String[] args) {
        TreeNode a=new TreeNode(1,new TreeNode(2),new TreeNode(3));
        TreeNode b=new TreeNode(1,new TreeNode(2),new TreeNode(3));
        System.out.println(new SameTree_100().isSameTree(a,b)); // true
    }
}
