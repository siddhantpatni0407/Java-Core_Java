package com.sid.leetcode.hard;

/**
 * LeetCode 25 - Reverse Nodes in k-Group.
 * Reverses a group only after confirming that k nodes remain. A trailing
 * group with fewer than k nodes is left unchanged.
 *
 * Time: O(N), Space: O(1).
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
                break; // Fewer than k nodes remain.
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

        public ListNode() { }
        public ListNode(int val) { this.val = val; }
        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3,
                new ListNode(4, new ListNode(5)))));
        ListNode result = new ReverseNodesInKGroup_25().reverseKGroup(head, 2);
        while (result != null) {
            System.out.print(result.val + (result.next == null ? "" : " -> "));
            result = result.next;
        }
    }
}
