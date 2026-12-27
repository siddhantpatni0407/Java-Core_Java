package com.sid.leetcode.hard;

/**
 * LeetCode 25 - Reverse Nodes in k-Group
 *
 * Problem definition:
 * Reverse the nodes of a linked list in consecutive groups of size k.
 *
 * Input:
 * The head of a singly linked list and a positive integer k.
 *
 * Expected output:
 * Return the head of the modified linked list.
 *
 * Rules and constraints:
 * Only complete groups of k nodes are reversed. A final group containing fewer than k nodes remains unchanged; node values themselves are not swapped.
 *
 * Example:
 * head = 1 -> 2 -> 3 -> 4 -> 5, k = 2
 * 2 -> 1 -> 4 -> 3 -> 5.
 *
 * Solution overview:
 * Check that a complete group exists, reverse its pointers, and connect it to the previous group. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/reverse-nodes-in-k-group/
 */
public class ReverseNodesInKGroup_25 {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (k <= 0) {
            throw new IllegalArgumentException("k must be positive");
        }
        if (head == null || k == 1) {
            return head;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode groupPrevious = dummy;
        while (true) {
            ListNode kth = getKthNode(groupPrevious, k);
            if (kth == null) {
                break;
                // Fewer than k nodes remain.
            }
            ListNode groupNext = kth.next;
            ListNode previous = groupNext;
            ListNode current = groupPrevious.next;
            // Reverse pointers within this complete group.
            while (current != groupNext) {
                ListNode next = current.next;
                current.next = previous;
                previous = current;
                current = next;
            }
            ListNode oldGroupFirst = groupPrevious.next;
            groupPrevious.next = kth;
            groupPrevious = oldGroupFirst;
        }
        return dummy.next;
    }

    private ListNode getKthNode(ListNode start, int k) {
        ListNode current = start;
        for (int i = 0; i < k && current != null; i++) {
            current = current.next;
        }
        return current;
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
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode result = new ReverseNodesInKGroup_25().reverseKGroup(head, 2);
        while (result != null) {
            System.out.print(result.val + (result.next == null ? "" : " -> "));
            result = result.next;
        }
    }
}
