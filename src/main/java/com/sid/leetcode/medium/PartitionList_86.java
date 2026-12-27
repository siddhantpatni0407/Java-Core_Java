package com.sid.leetcode.medium;

/**
 * LeetCode 86 - Partition List
 *
 * Problem definition:
 * Rearrange a linked list so that nodes with values smaller than x appear before nodes with values greater than or equal to x.
 *
 * Input:
 * The head of a singly linked list and an integer x.
 *
 * Expected output:
 * Return the head of the partitioned list.
 *
 * Rules and constraints:
 * Preserve the original relative order within both partitions. Every node must appear exactly once in the resulting list.
 *
 * Example:
 * head = 1 -> 4 -> 3 -> 2 -> 5 -> 2, x = 3
 * 1 -> 2 -> 2 -> 4 -> 3 -> 5.
 *
 * Solution overview:
 * Build two linked lists for the less-than and greater-or-equal partitions, then connect them. O(N) time and O(1) extra space.
 *
 * Problem link:
 * https://leetcode.com/problems/partition-list/
 */
public class PartitionList_86 {
    public ListNode partition(ListNode head, int x) {
        ListNode lessDummy = new ListNode(0), greaterDummy = new ListNode(0);
        ListNode less = lessDummy, greater = greaterDummy;
        while (head != null) {
            ListNode next = head.next;
            head.next = null;
            if (head.val < x) {
                less.next = head;
                less = head;
            } else {
                greater.next = head;
                greater = head;
            }
            head = next;
        }
        less.next = greaterDummy.next;
        return lessDummy.next;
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
        ListNode h = new ListNode(1, new ListNode(4, new ListNode(3, new ListNode(2, new ListNode(5, new ListNode(2))))));
        ListNode r = new PartitionList_86().partition(h, 3);
        while (r != null) {
            System.out.print(r.val + " ");
            r = r.next;
        }
    }
}
