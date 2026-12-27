package com.sid.leetcode.medium;

/**
 * LeetCode 92 - Reverse Linked List II
 *
 * Problem definition:
 * Reverse the nodes of a singly linked list between two given one-based positions, including both endpoints.
 *
 * Input:
 * The head of a singly linked list and positions left and right.
 *
 * Expected output:
 * Return the head of the modified list.
 *
 * Rules and constraints:
 * Only the selected segment is reversed; nodes outside the segment keep their relative order. Positions are valid and left is not greater than right.
 *
 * Example:
 * head = 1 -> 2 -> 3 -> 4 -> 5, left = 2, right = 4
 * 1 -> 4 -> 3 -> 2 -> 5.
 *
 * Solution overview:
 * Use in-place pointer rewiring with a dummy head to reverse the selected segment. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/reverse-linked-list-ii/
 */
public class ReverseLinkedListII_92 {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right)
            return head;
        if (left < 1 || right < left)
            throw new IllegalArgumentException("Invalid positions");
        ListNode dummy = new ListNode(0, head), before = dummy;
        for (int i = 1; i < left; i++) {
            if (before.next == null)
                throw new IllegalArgumentException("left exceeds list length");
            before = before.next;
        }
        ListNode current = before.next;
        if (current == null)
            throw new IllegalArgumentException("left exceeds list length");
        for (int i = 0; i < right - left; i++) {
            if (current.next == null)
                throw new IllegalArgumentException("right exceeds list length");
            ListNode moving = current.next;
            current.next = moving.next;
            moving.next = before.next;
            before.next = moving;
        }
        return dummy.next;
    }

    public static class ListNode {
        public int val;
        public ListNode next;
        public ListNode() {
        }
        public ListNode(int val) {
            this.val = val;
        }
        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        ListNode h = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode r = new ReverseLinkedListII_92().reverseBetween(h, 2, 4);
        while (r != null) {
            System.out.print(r.val + " ");
            r = r.next;
        }
    }
}
