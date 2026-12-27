package com.sid.leetcode.medium;

/** LeetCode 98 - Validate Binary Search Tree. Validates strict value bounds recursively. */
public class ValidateBinarySearchTree_98 {
    public boolean isValidBST(TreeNode root) {
        return validate(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    private boolean validate(TreeNode node,long lower,long upper) {
        if(node==null)return true;
        if(node.val<=lower||node.val>=upper)return false;
        return validate(node.left,lower,node.val)&&validate(node.right,node.val,upper);
    }
    public static class TreeNode {
        public int val;public TreeNode left,right;
        public TreeNode(){}public TreeNode(int val){this.val=val;}
        public TreeNode(int val,TreeNode left,TreeNode right){this.val=val;this.left=left;this.right=right;}
    }
    public static void main(String[] args) {
        TreeNode root=new TreeNode(2,new TreeNode(1),new TreeNode(3));
        System.out.println(new ValidateBinarySearchTree_98().isValidBST(root)); // true
    }
}
