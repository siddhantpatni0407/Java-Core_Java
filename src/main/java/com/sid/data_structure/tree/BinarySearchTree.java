package com.sid.data_structure.tree;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Implement a Binary Search Tree with insert, search, delete,
 * and inorder, preorder, and postorder traversals.
 *
 * Average operation time: O(log n); worst case: O(n) for an unbalanced tree.
 * Space: O(n), with O(h) recursion stack for tree operations.
 */
public class BinarySearchTree {

    private static class Node {
        private final int value;
        private Node left;
        private Node right;

        private Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node node, int value) {
        if (node == null) return new Node(value);
        if (value < node.value) node.left = insert(node.left, value);
        else if (value > node.value) node.right = insert(node.right, value);
        return node; // Duplicate values are ignored.
    }

    public boolean contains(int value) {
        Node current = root;
        while (current != null) {
            if (value == current.value) return true;
            current = value < current.value ? current.left : current.right;
        }
        return false;
    }

    public void delete(int value) {
        root = delete(root, value);
    }

    private Node delete(Node node, int value) {
        if (node == null) return null;

        if (value < node.value) {
            node.left = delete(node.left, value);
        } else if (value > node.value) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node successor = minimum(node.right);
            Node replacement = new Node(successor.value);
            replacement.left = node.left;
            replacement.right = delete(node.right, successor.value);
            return replacement;
        }
        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    public List<Integer> preorder() {
        List<Integer> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }

    public List<Integer> postorder() {
        List<Integer> result = new ArrayList<>();
        postorder(root, result);
        return result;
    }

    private void inorder(Node node, List<Integer> result) {
        if (node == null) return;
        inorder(node.left, result);
        result.add(node.value);
        inorder(node.right, result);
    }

    private void preorder(Node node, List<Integer> result) {
        if (node == null) return;
        result.add(node.value);
        preorder(node.left, result);
        preorder(node.right, result);
    }

    private void postorder(Node node, List<Integer> result) {
        if (node == null) return;
        postorder(node.left, result);
        postorder(node.right, result);
        result.add(node.value);
    }

    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{50, 30, 70, 20, 40, 60, 80}) {
            tree.insert(value);
        }

        System.out.println("Inorder: " + tree.inorder());
        System.out.println("Preorder: " + tree.preorder());
        System.out.println("Postorder: " + tree.postorder());
        System.out.println("Contains 60: " + tree.contains(60));

        tree.delete(30);
        System.out.println("After deleting 30: " + tree.inorder());
    }
}
