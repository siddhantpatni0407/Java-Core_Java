package com.sid.leetcode.easy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** LeetCode 94 - Binary Tree Inorder Traversal. Iterative DFS using a stack. */
public class BinaryTreeInorderTraversal_94 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result=new ArrayList<>();
        Deque<TreeNode> stack=new ArrayDeque<>();
        TreeNode current=root;
        while(current!=null||!stack.isEmpty()){
            while(current!=null){stack.push(current);current=current.left;}
            current=stack.pop();result.add(current.val);current=current.right;
        }
        return result;
    }
    public static class TreeNode {
        public int val;public TreeNode left,right;
        public TreeNode(){}public TreeNode(int val){this.val=val;}
        public TreeNode(int val,TreeNode left,TreeNode right){this.val=val;this.left=left;this.right=right;}
    }
    public static void main(String[] args) {
        TreeNode root=new TreeNode(1,null,new TreeNode(2,new TreeNode(3),null));
        System.out.println(new BinaryTreeInorderTraversal_94().inorderTraversal(root)); // [1,3,2]
    }
}
