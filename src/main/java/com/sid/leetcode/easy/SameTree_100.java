package com.sid.leetcode.easy;

/**
 * LeetCode 100 - Same Tree
 *
 * Problem definition:
 * Determine whether two binary trees have identical structure and equal values at every corresponding node.
 *
 * Input:
 * The root nodes p and q of two binary trees, either of which may be null.
 *
 * Expected output:
 * Return true when the trees are structurally identical and all corresponding node values match; otherwise return false.
 *
 * Rules and constraints:
 * Two empty trees are equal. If only one corresponding node is null, or their values differ, the trees are not the same.
 *
 * Example:
 * p = [1, 2, 3], q = [1, 2, 3]
 * true.
 *
 * Solution overview:
 * Recursively compare corresponding nodes and both subtrees. O(N) time and O(H) recursion space.
 *
 * Problem link:
 * https://leetcode.com/problems/same-tree/
 */
public class SameTree_100 {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null)
            return p == q;
        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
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
        TreeNode a = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode b = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        System.out.println(new SameTree_100().isSameTree(a, b));
        // true
    }
}
