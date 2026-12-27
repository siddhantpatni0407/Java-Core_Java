package com.sid.leetcode.medium;

/**
 * Definition for singly-linked list.
 */
class ListNode {
    int val;
    ListNode next;
    ListNode() {
    }
    ListNode(int val) {
        this.val = val;
    }
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
/**
 * LeetCode 2 - Add Two Numbers
 *
 * Problem definition:
 * Add two non-negative integers represented by singly linked lists. Each node stores one digit, with the least significant digit at the head.
 *
 * Input:
 * Two non-empty linked-list heads l1 and l2.
 *
 * Expected output:
 * Return a linked list representing the sum, also in reverse digit order.
 *
 * Rules and constraints:
 * Each node stores a digit from 0 through 9. Either input may have a different length, and a final carry may create another node.
 *
 * Example:
 * l1 = 2 -> 4 -> 3, l2 = 5 -> 6 -> 4
 * 7 -> 0 -> 8, representing 342 + 465 = 807.
 *
 * Solution overview:
 * Traverse both lists together, add digits and carry, and create result nodes. O(max(N, M)) time and O(max(N, M)) output space.
 *
 * Problem link:
 * https://leetcode.com/problems/add-two-numbers/
 */
public class AddTwoNumbers_2 {
    /**
     * Adds two numbers represented as linked lists (digits stored in reverse order).
     *
     * @param l1 First number as linked list
     * @param l2 Second number as linked list
     * @return Sum as a linked list in reverse order
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyHead = new ListNode(0);
        ListNode current = dummyHead;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;
        }
        return dummyHead.next;
    }
    // Utility: Create a list from digits
    public static ListNode createList(int[] digits) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int digit : digits) {
            current.next = new ListNode(digit);
            current = current.next;
        }
        return dummy.next;
    }
    // Utility: Print a linked list
    public static void printList(ListNode node) {
        while (node != null) {
            System.out.print(node.val);
            node = node.next;
            if (node != null)
                System.out.print(" -> ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        AddTwoNumbers_2 adder = new AddTwoNumbers_2();
        System.out.println("Test Case 1: (2 -> 4 -> 3) + (5 -> 6 -> 4)");
        printList(adder.addTwoNumbers(createList(new int[]{
            2,
            4,
            3
        }
        ), createList(new int[]{
            5,
            6,
            4
        }
        )));
        // 7 -> 0 -> 8
        System.out.println("Test Case 2: (0) + (0)");
        printList(adder.addTwoNumbers(createList(new int[]{
            0
        }
        ), createList(new int[]{
            0
        }
        )));
        // 0
        System.out.println("Test Case 3: (9 -> 9 -> 9 -> 9 -> 9 -> 9 -> 9) + (9 -> 9 -> 9 -> 9)");
        printList(adder.addTwoNumbers(createList(new int[]{
            9,
            9,
            9,
            9,
            9,
            9,
            9
        }
        ), createList(new int[]{
            9,
            9,
            9,
            9
        }
        )));
        // 8 -> 9 -> 9 -> 9 -> 0 -> 0 -> 0 -> 1
        System.out.println("Test Case 4: (1 -> 8) + (0)");
        printList(adder.addTwoNumbers(createList(new int[]{
            1,
            8
        }
        ), createList(new int[]{
            0
        }
        )));
        // 1 -> 8
        System.out.println("Test Case 5: (9) + (1)");
        printList(adder.addTwoNumbers(createList(new int[]{
            9
        }
        ), createList(new int[]{
            1
        }
        )));
        // 0 -> 1
    }
}
