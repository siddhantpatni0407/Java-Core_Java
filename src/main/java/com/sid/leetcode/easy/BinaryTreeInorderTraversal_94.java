package com.sid.leetcode.easy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 94 - Binary Tree Inorder Traversal
 *
 * Problem definition:
 * Return the inorder traversal of a binary tree, visiting the left subtree, the current node and then the right subtree.
 *
 * Input:
 * The root node of a binary tree, or null for an empty tree.
 *
 * Expected output:
 * Return a list of node values in inorder sequence.
 *
 * Rules and constraints:
 * The tree may be empty. Each node is visited exactly once; the traversal may be implemented recursively or iteratively.
 *
 * Example:
 * root = [1, null, 2, 3]
 * [1, 3, 2].
 *
 * Solution overview:
 * Use an explicit stack to walk to each leftmost node, visit it, and then traverse its right subtree. O(N) time and O(H) stack space.
 *
 * Problem link:
 * https://leetcode.com/problems/binary-tree-inorder-traversal/
 */
public class BinaryTreeInorderTraversal_94 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            result.add(current.val);
            current = current.right;
        }
        return result;
    }

    public static class TreeNode {
        public int val;
        public TreeNode left, right;
        public TreeNode() {
        }
        public TreeNode(int val) {
            this.val = val;
        }
        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        System.out.println(new BinaryTreeInorderTraversal_94().inorderTraversal(root));
        // [1,3,2]
    }
}
