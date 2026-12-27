package com.sid.leetcode.easy;

/** LeetCode 83 - Remove Duplicates from Sorted List. Keeps one node per value. */
public class RemoveDuplicatesFromSortedList_83 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current=head;
        while(current!=null&&current.next!=null){
            if(current.val==current.next.val)current.next=current.next.next;
            else current=current.next;
        }
        return head;
    }
    public static class ListNode {
        public int val;public ListNode next;
        public ListNode(){} public ListNode(int val){this.val=val;}
        public ListNode(int val,ListNode next){this.val=val;this.next=next;}
    }
    public static void main(String[] args) {
        ListNode h=new ListNode(1,new ListNode(1,new ListNode(2)));
        ListNode r=new RemoveDuplicatesFromSortedList_83().deleteDuplicates(h);
        while(r!=null){System.out.print(r.val+" ");r=r.next;}
    }
}
