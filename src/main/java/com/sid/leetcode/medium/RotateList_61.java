package com.sid.leetcode.medium;

/**
 * LeetCode 61 - Rotate List
 *
 * Problem definition:
 * Rotate a singly linked list to the right by k positions.
 *
 * Input:
 * The head of a singly linked list and a non-negative integer k.
 *
 * Expected output:
 * Return the head of the list after the right rotation.
 *
 * Rules and constraints:
 * Each rotation moves the final node to the front. Rotating by a multiple of the list length leaves the list unchanged; an empty list remains empty.
 *
 * Example:
 * head = 1 -> 2 -> 3 -> 4 -> 5, k = 2
 * 4 -> 5 -> 1 -> 2 -> 3.
 *
 * Solution overview:
 * Find the length, connect the tail to the head temporarily, then break the cycle at the new tail. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/rotate-list/
 */
public class RotateList_61 {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0)
            return head;
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        int shift = k % length;
        if (shift == 0)
            return head;
        tail.next = head;
        int stepsToNewTail = length - shift;
        ListNode newTail = tail;
        while (stepsToNewTail-- > 0)
            newTail = newTail.next;
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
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
        ListNode r = new RotateList_61().rotateRight(h, 2);
        while (r != null) {
            System.out.print(r.val + " ");
            r = r.next;
        }
    }
}
