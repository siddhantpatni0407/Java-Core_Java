package com.sid.leetcode.easy;

/**
 * LeetCode 21 - Merge Two Sorted Lists.
 * Reuses existing list nodes and attaches the smaller current node each time.
 *
 * Time: O(N + M), Space: O(1) auxiliary space.
 */
public class MergeTwoSortedLists_21 {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        tail.next = list1 != null ? list1 : list2;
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
        ListNode first = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode second = new ListNode(1, new ListNode(3, new ListNode(4)));
        ListNode result = new MergeTwoSortedLists_21().mergeTwoLists(first, second);

        while (result != null) {
            System.out.print(result.val + (result.next == null ? "" : " -> "));
            result = result.next;
        }
    }
}
