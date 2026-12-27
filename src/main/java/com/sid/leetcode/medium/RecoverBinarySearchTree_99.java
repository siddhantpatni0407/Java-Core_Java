package com.sid.leetcode.medium;

/** LeetCode 99 - Recover Binary Search Tree. Finds two swapped nodes in inorder order. */
public class RecoverBinarySearchTree_99 {
    private TreeNode previous,first,second;
    public void recoverTree(TreeNode root) {
        previous=first=second=null;
        inorder(root);
        if(first!=null&&second!=null){int temp=first.val;first.val=second.val;second.val=temp;}
    }
    private void inorder(TreeNode node) {
        if(node==null)return;
        inorder(node.left);
        if(previous!=null&&previous.val>node.val){
            if(first==null)first=previous;
            second=node;
        }
        previous=node;
        inorder(node.right);
    }
    public static class TreeNode {
        public int val;public TreeNode left,right;
        public TreeNode(){}public TreeNode(int val){this.val=val;}
        public TreeNode(int val,TreeNode left,TreeNode right){this.val=val;this.left=left;this.right=right;}
    }
    public static void main(String[] args) {
        TreeNode root=new TreeNode(3,new TreeNode(1),new TreeNode(4,new TreeNode(2),null));
        new RecoverBinarySearchTree_99().recoverTree(root);
        System.out.println(root.val); // 2
    }
}
