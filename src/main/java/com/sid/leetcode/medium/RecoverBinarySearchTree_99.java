package com.sid.leetcode.medium;

/**
 * LeetCode 99 - Recover Binary Search Tree
 *
 * Problem definition:
 * Restore a binary search tree in which the values of exactly two nodes have been swapped by mistake.
 *
 * Input:
 * The root of a binary search tree whose two node values were exchanged.
 *
 * Expected output:
 * Correct the tree by swapping the values back, without changing its structure.
 *
 * Rules and constraints:
 * Exactly two node values are misplaced. The original tree structure is valid and only the two values need to be recovered.
 *
 * Example:
 * An inorder traversal produces [1, 3, 2, 4] instead of sorted order.
 * After recovery, inorder traversal is [1, 2, 3, 4].
 *
 * Solution overview:
 * Use inorder traversal to find the two values that violate sorted order, then swap them. O(N) time and O(H) recursive stack space.
 *
 * Problem link:
 * https://leetcode.com/problems/recover-binary-search-tree/
 */
public class RecoverBinarySearchTree_99 {
    private TreeNode previous, first, second;
    public void recoverTree(TreeNode root) {
        previous = first = second = null;
        inorder(root);
        if (first != null && second != null) {
            int temp = first.val;
            first.val = second.val;
            second.val = temp;
        }
    }

    private void inorder(TreeNode node) {
        if (node == null)
            return;
        inorder(node.left);
        if (previous != null && previous.val > node.val) {
            if (first == null)
                first = previous;
            second = node;
        }
        previous = node;
        inorder(node.right);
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
        TreeNode root = new TreeNode(3, new TreeNode(1), new TreeNode(4, new TreeNode(2), null));
        new RecoverBinarySearchTree_99().recoverTree(root);
        System.out.println(root.val);
        // 2
    }
}
