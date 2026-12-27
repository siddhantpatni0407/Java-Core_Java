package com.sid.leetcode.medium;

/**
 * LeetCode 19 - Remove Nth Node From End of List.
 * A fast pointer moves n nodes ahead; moving fast and slow together leaves
 * slow immediately before the node that must be removed.
 *
 * Time: O(N), Space: O(1).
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
        }

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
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
        ListNode head = new ListNode(1,
                new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode result = new RemoveNthNodeFromEndOfList_19().removeNthFromEnd(head, 2);
        while (result != null) {
            System.out.print(result.val + (result.next == null ? "" : " -> "));
            result = result.next;
        }
    }
}
