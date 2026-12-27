package com.sid.leetcode.medium;

/**
 * LeetCode 24 - Swap Nodes in Pairs
 *
 * Problem definition:
 * Swap every adjacent pair of nodes in a singly linked list and return the updated head.
 *
 * Input:
 * The head of a singly linked list.
 *
 * Expected output:
 * Return the head after swapping nodes in pairs.
 *
 * Rules and constraints:
 * Swap node links rather than only their values. If the list has an odd number of nodes, the last node remains in place.
 *
 * Example:
 * head = 1 -> 2 -> 3 -> 4
 * 2 -> 1 -> 4 -> 3.
 *
 * Solution overview:
 * Use a dummy node and rewire each adjacent pair iteratively. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/swap-nodes-in-pairs/
 */
public class SwapNodesInPairs_24 {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode previous = dummy;
        while (previous.next != null && previous.next.next != null) {
            ListNode first = previous.next;
            ListNode second = first.next;
            first.next = second.next;
            second.next = first;
            previous.next = second;
            previous = first;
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
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4))));
        ListNode result = new SwapNodesInPairs_24().swapPairs(head);
        while (result != null) {
            System.out.print(result.val + (result.next == null ? "" : " -> "));
            result = result.next;
        }
    }
}
