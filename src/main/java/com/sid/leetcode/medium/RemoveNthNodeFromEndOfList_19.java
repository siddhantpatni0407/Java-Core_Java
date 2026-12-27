package com.sid.leetcode.medium;

/**
 * LeetCode 19 - Remove Nth Node From End of List
 *
 * Problem definition:
 * Remove the node that is n positions from the end of a singly linked list.
 *
 * Input:
 * The head of a singly linked list and a valid positive integer n.
 *
 * Expected output:
 * Return the head of the updated list after removing that node.
 *
 * Rules and constraints:
 * The list length is at least n. The node is removed by changing links, not by returning its value.
 *
 * Example:
 * head = 1 -> 2 -> 3 -> 4 -> 5, n = 2
 * 1 -> 2 -> 3 -> 5.
 *
 * Solution overview:
 * Use two pointers separated by n nodes and a dummy head to handle removal of the first node. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 */
public class RemoveNthNodeFromEndOfList_19 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy;
        ListNode slow = dummy;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
            if (fast == null) {
                throw new IllegalArgumentException("n cannot exceed the list length");
            }
        } while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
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
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode result = new RemoveNthNodeFromEndOfList_19().removeNthFromEnd(head, 2);
        while (result != null) {
            System.out.print(result.val + (result.next == null ? "" : " -> "));
            result = result.next;
        }
    }
}
