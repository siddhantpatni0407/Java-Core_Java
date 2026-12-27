package com.sid.leetcode.easy;

/**
 * LeetCode 83 - Remove Duplicates from Sorted List
 *
 * Problem definition:
 * Remove repeated values from a sorted singly linked list so that each distinct value appears once.
 *
 * Input:
 * The head of a non-decreasing sorted singly linked list.
 *
 * Expected output:
 * Return the head of the deduplicated list.
 *
 * Rules and constraints:
 * Keep one node for each distinct value. Because the list is sorted, duplicates occur consecutively.
 *
 * Example:
 * head = 1 -> 1 -> 2 -> 3 -> 3
 * 1 -> 2 -> 3.
 *
 * Solution overview:
 * Walk through the list and bypass a node when it equals the current node. O(N) time and O(1) space.
 *
 * Problem link:
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list/
 */
public class RemoveDuplicatesFromSortedList_83 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.val == current.next.val)
                current.next = current.next.next;
            else current = current.next;
        }
        return head;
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
        ListNode h = new ListNode(1, new ListNode(1, new ListNode(2)));
        ListNode r = new RemoveDuplicatesFromSortedList_83().deleteDuplicates(h);
        while (r != null) {
            System.out.print(r.val + " ");
            r = r.next;
        }
    }
}
