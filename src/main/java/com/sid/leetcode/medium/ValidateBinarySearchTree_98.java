package com.sid.leetcode.medium;

/**
 * LeetCode 98 - Validate Binary Search Tree
 *
 * Problem definition:
 * Determine whether a binary tree satisfies the strict binary-search-tree ordering property.
 *
 * Input:
 * The root node of a binary tree, or null for an empty tree.
 *
 * Expected output:
 * Return true if the tree is a valid binary search tree and false otherwise.
 *
 * Rules and constraints:
 * Every value in a node's left subtree must be strictly smaller than the node value, and every value in its right subtree must be strictly larger. The rule applies to all descendants, not only direct children.
 *
 * Example:
 * root = [2, 1, 3]
 * true.
 *
 * Solution overview:
 * Traverse the tree while carrying exclusive lower and upper bounds for each subtree. O(N) time and O(H) recursion space.
 *
 * Problem link:
 * https://leetcode.com/problems/validate-binary-search-tree/
 */
public class ValidateBinarySearchTree_98 {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long lower, long upper) {
        if (node == null)
            return true;
        if (node.val <= lower || node.val >= upper)
            return false;
        return validate(node.left, lower, node.val) && validate(node.right, node.val, upper);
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
        TreeNode root = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        System.out.println(new ValidateBinarySearchTree_98().isValidBST(root));
        // true
    }
}
