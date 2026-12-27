package com.sid.leetcode.hard;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * LeetCode 23 - Merge k Sorted Lists
 *
 * Problem definition:
 * Merge multiple sorted linked lists into one linked list whose values are in non-decreasing order.
 *
 * Input:
 * An array of k sorted singly linked-list heads.
 *
 * Expected output:
 * Return the head of the merged sorted list.
 *
 * Rules and constraints:
 * Any input list may be empty. The merged list must contain all nodes from all input lists.
 *
 * Example:
 * lists = [[1,4,5], [1,3,4], [2,6]]
 * 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6.
 *
 * Solution overview:
 * Use a min-heap containing the current head from each non-empty list. O(N log K) time and O(K) heap space.
 *
 * Problem link:
 * https://leetcode.com/problems/merge-k-sorted-lists/
 */
public class MergeKSortedLists_23 {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(Comparator.comparingInt(node -> node.val));
        for (ListNode node : lists) {
            if (node != null) {
                minHeap.offer(node);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();
            tail.next = smallest;
            tail = tail.next;
            if (smallest.next != null) {
                minHeap.offer(smallest.next);
            }
        }
        tail.next = null;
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
        ListNode[] lists = {
            new ListNode(1,
            new ListNode(4,
            new ListNode(5))),
            new ListNode(1,
            new ListNode(3,
            new ListNode(4))),
            new ListNode(2,
            new ListNode(6))
        };
        ListNode result = new MergeKSortedLists_23().mergeKLists(lists);
        while (result != null) {
            System.out.print(result.val + (result.next == null ? "" : " -> "));
            result = result.next;
        }
    }
}
